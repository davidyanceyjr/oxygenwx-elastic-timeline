package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalogEntry
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal enum class ReleaseSelectionSource { SETTINGS, RESTORE }

internal sealed interface ReleaseWorldSelectionAction {
    val source: ReleaseSelectionSource

    data class Installed(
        val entry: InstalledThemeCatalogEntry,
        override val source: ReleaseSelectionSource,
    ) : ReleaseWorldSelectionAction

    data class Bundled(
        val world: CatalogWorld,
        override val source: ReleaseSelectionSource = ReleaseSelectionSource.SETTINGS,
    ) : ReleaseWorldSelectionAction
}

internal data class ReleaseWorldSelectionRequest(
    val requestId: Long,
    val action: ReleaseWorldSelectionAction,
)

/** Makes one startup restore decision per host; later imports require explicit row selection. */
internal class ReleaseStartupRestoreGate {
    private var evaluated = false

    fun chooseOnce(
        savedPackId: String?,
        eligibleEntries: List<InstalledThemeCatalogEntry>,
    ): InstalledThemeCatalogEntry? {
        if (evaluated) return null
        evaluated = true
        return savedPackId?.let { saved -> eligibleEntries.firstOrNull { it.id.value == saved } }
    }
}

/** Conflates queued UI actions while preserving a process-wide request sequence. */
internal class ReleaseWorldSelectionRequests(
    private val nextId: () -> Long = ReleaseWorldSelectionProcess::nextRequestId,
) {
    private val mutableLatest = MutableStateFlow<ReleaseWorldSelectionRequest?>(null)
    val latest: StateFlow<ReleaseWorldSelectionRequest?> = mutableLatest.asStateFlow()

    fun submit(action: ReleaseWorldSelectionAction): ReleaseWorldSelectionRequest {
        val request = ReleaseWorldSelectionRequest(nextId(), action)
        mutableLatest.value = request
        return request
    }

    fun isCurrent(requestId: Long): Boolean = mutableLatest.value?.requestId == requestId

    fun invalidate() {
        mutableLatest.value = null
    }
}

/** Process-level barrier for request completion, worker cleanup, and draw-node detachment. */
internal class ReleaseWorldHostRegistry {
    private val lock = Any()
    private val hosts = LinkedHashMap<Long, HostLease>()
    private var nextHostId = 1L

    fun registerHost(): HostLease = synchronized(lock) {
        HostLease(this, nextHostId++).also { hosts[it.id] = it }
    }

    suspend fun awaitOtherHosts(host: HostLease) {
        while (true) {
            val others = synchronized(lock) { hosts.values.filter { it !== host }.map { it.finished } }
            if (others.isEmpty()) return
            others.forEach { it.await() }
        }
    }

    private fun unregister(host: HostLease) {
        synchronized(lock) { hosts.remove(host.id, host) }
        host.finished.complete(Unit)
    }

    internal class HostLease internal constructor(
        private val registry: ReleaseWorldHostRegistry,
        internal val id: Long,
    ) {
        internal val finished = CompletableDeferred<Unit>()
        private val lock = Any()
        private var leaving = false
        private var outstandingWork = 0
        private var retainedDrawOwners = 0
        private var completed = false

        fun beginWork(): AutoCloseable {
            synchronized(lock) { outstandingWork++ }
            return AutoCloseable { synchronized(lock) { outstandingWork-- ; maybeComplete() } }
        }

        fun setRetainedDrawOwnerCount(count: Int) {
            synchronized(lock) {
                retainedDrawOwners = count
                maybeComplete()
            }
        }

        fun markLeaving() {
            synchronized(lock) {
                leaving = true
                maybeComplete()
            }
        }

        private fun maybeComplete() {
            if (leaving && outstandingWork == 0 && retainedDrawOwners == 0 && !completed) {
                completed = true
                registry.unregister(this)
            }
        }
    }
}

internal class ReleaseWorldSelectionGate {
    private val mutex = Mutex()

    suspend fun <T> withExclusiveRequest(block: suspend () -> T): T = mutex.withLock { block() }
}

internal fun <T> commitReleaseInstalledSelection(
    entry: InstalledThemeCatalogEntry,
    worldChoice: CatalogWorldChoice<T>,
    publish: () -> Boolean,
    persist: (InstalledThemeCatalogEntry) -> Unit,
): Boolean {
    if (!publish()) return false
    worldChoice.commitInstalledEntry(entry)
    persist(entry)
    return true
}

internal fun <T> commitReleaseBundledSelection(
    world: CatalogWorld,
    worldChoice: CatalogWorldChoice<T>,
    clearSavedPackId: () -> Unit,
    retireVisibleOwner: () -> Unit,
) {
    worldChoice.choose(world)
    clearSavedPackId()
    retireVisibleOwner()
}

internal object ReleaseWorldSelectionProcess {
    val hostRegistry = ReleaseWorldHostRegistry()
    val selectionGate = ReleaseWorldSelectionGate()

    fun nextRequestId(): Long = ReleaseWorldObservationLedger.nextRequestId()
}
