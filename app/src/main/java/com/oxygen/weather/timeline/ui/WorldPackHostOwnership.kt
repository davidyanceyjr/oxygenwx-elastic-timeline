package com.oxygen.weather.timeline.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CompletableDeferred

/** One candidate and its registered draw inputs, published as a single UI-owner value. */
internal data class WorldPackOwnedComposition<S>(
    val ownerId: String,
    val requestId: Long,
    val candidate: WorldPackCandidateOwner,
    val composition: S,
)

/** UI-thread lifecycle ledger for candidate publication and draw-node detachment. */
internal class WorldPackHostOwnership<S>(
    private val observe: (String) -> Unit = {},
    private val onRetainedCandidateCountChanged: (Int) -> Unit = {},
) {
    var visible by mutableStateOf<WorldPackOwnedComposition<S>?>(null)
        private set

    private var retiring: WorldPackOwnedComposition<S>? = null
    private var requestSequence = 0L
    private var currentRequestId = 0L
    private var hostLeaving = false
    private val drawRecorded = mutableSetOf<String>()
    private val drawDetachWaiters = mutableMapOf<String, CompletableDeferred<Unit>>()

    val retiringOwnerId: String? get() = retiring?.ownerId
    val retainedCandidateCount: Int get() = (if (visible != null) 1 else 0) + (if (retiring != null) 1 else 0)

    fun beginRequest(): Long? {
        if (hostLeaving) {
            emit("request-rejected:host-leaving")
            return null
        }
        retiring?.let {
            emit("request-rejected:retiring:${it.ownerId}")
            return null
        }
        requestSequence += 1L
        currentRequestId = requestSequence
        emit("request:${currentRequestId}")
        return currentRequestId
    }

    fun isCurrentRequest(requestId: Long): Boolean = !hostLeaving && requestId == currentRequestId

    fun invalidatePending(reason: String) {
        requestSequence += 1L
        currentRequestId = requestSequence
        emit("request-invalidated:${currentRequestId}:$reason")
    }

    fun publish(
        requestId: Long,
        candidate: WorldPackCandidateOwner,
        composition: S,
        packId: String,
        contentIdentity: String,
    ): Boolean {
        if (!isCurrentRequest(requestId)) {
            emit("prepared-rejected:$requestId:superseded")
            closeUnpublished(candidate, "superseded")
            return false
        }
        if (retiring != null) {
            emit("prepared-rejected:$requestId:retiring-owner")
            closeUnpublished(candidate, "retiring-owner")
            return false
        }

        val ownerId = "$requestId:$packId:$contentIdentity"
        val old = visible
        emit("prepared:$ownerId")
        if (old != null) {
            retiring = old
            drawDetachWaiters[old.ownerId] = CompletableDeferred()
            emit("retiring:${old.ownerId}")
        }
        visible = WorldPackOwnedComposition(ownerId, requestId, candidate, composition)
        emit("published:$ownerId")
        onRetainedCandidateCountChanged(retainedCandidateCount)
        return true
    }

    fun reject(requestId: Long, candidate: WorldPackCandidateOwner?, reason: String) {
        val state = if (isCurrentRequest(requestId)) "current" else "superseded"
        emit("rejected:$requestId:$state:$reason")
        candidate?.let { closeUnpublished(it, "rejected:$reason") }
    }

    /** Removes the visible state and keeps its owner open until its keyed draw node disposes. */
    fun retireVisible(reason: String) {
        invalidatePending(reason)
        val old = visible ?: return
        check(retiring == null) { "A world candidate is already waiting for draw detachment" }
        visible = null
        retiring = old
        drawDetachWaiters[old.ownerId] = CompletableDeferred()
        emit("detach-requested:${old.ownerId}:$reason")
        onRetainedCandidateCountChanged(retainedCandidateCount)
    }

    fun recordDraw(ownerId: String) {
        val owned = visible?.takeIf { it.ownerId == ownerId }
            ?: retiring?.takeIf { it.ownerId == ownerId }
        if (owned == null || !owned.candidate.isOpen) {
            emit("draw-after-close:$ownerId")
            return
        }
        if (drawRecorded.add(ownerId)) emit("drawn:$ownerId")
    }

    /** Called by DisposableEffect only after the keyed Canvas subtree is removed. */
    fun drawNodeDetached(ownerId: String) {
        val owned = when {
            retiring?.ownerId == ownerId -> retiring.also { retiring = null }
            visible?.ownerId == ownerId -> visible.also { visible = null }
            else -> null
        } ?: return
        emit("detached:$ownerId")
        try {
            closeUnpublished(owned.candidate, "detached:$ownerId")
        } finally {
            drawDetachWaiters.remove(ownerId)?.complete(Unit)
            onRetainedCandidateCountChanged(retainedCandidateCount)
        }
    }

    /** Waits for an owner retired by the current request to leave its keyed draw subtree. */
    suspend fun awaitRetiringOwnerDetached() {
        val ownerId = retiring?.ownerId ?: return
        drawDetachWaiters[ownerId]?.await()
    }

    /** The parent stops work; the child draw node still supplies the close acknowledgment. */
    fun hostLeaving() {
        if (hostLeaving) return
        hostLeaving = true
        requestSequence += 1L
        currentRequestId = requestSequence
        emit("host-leaving:$currentRequestId")
    }

    private fun closeUnpublished(candidate: WorldPackCandidateOwner, reason: String) {
        if (!candidate.isOpen) {
            emit("closed-already:$reason")
            return
        }
        try {
            candidate.close()
            emit("closed:$reason")
        } catch (failure: Throwable) {
            emit("close-failed:$reason:${failure::class.java.simpleName}")
            throw failure
        }
    }

    private fun emit(event: String) {
        val admission = WorldPackCandidateLoader.admissionSnapshot()
        val visibleOwner = visible?.let { "${it.ownerId}:${it.candidate.isOpen}" } ?: "none"
        val retiringOwner = retiring?.let { "${it.ownerId}:${it.candidate.isOpen}" } ?: "none"
        observe(
            "$event hostVisible=$visibleOwner hostRetiring=$retiringOwner " +
                "hostRetained=$retainedCandidateCount loaderSlots=${admission.liveCandidateSlots} " +
                "loaderDecodedBytes=${admission.retainedDecodedBytes} " +
                "loaderDecodeInFlight=${admission.decodeInFlight}",
        )
    }
}
