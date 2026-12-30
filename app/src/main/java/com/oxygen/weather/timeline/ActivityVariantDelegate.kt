package com.oxygen.weather.timeline

import android.app.Activity
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.lifecycle.LifecycleCoroutineScope
import com.oxygen.weather.timeline.data.catalog.CatalogActivationCoordinator
import com.oxygen.weather.timeline.data.catalog.CatalogActivationState
import com.oxygen.weather.timeline.data.catalog.ActiveCatalogSelection
import com.oxygen.weather.timeline.data.catalog.PlaceSearcher
import com.oxygen.weather.timeline.data.catalog.SavedLocationRepository
import com.oxygen.weather.timeline.data.scenepack.InstalledThemeCatalogEntry
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGeneration
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGenerationMultiPlane
import com.oxygen.weather.timeline.data.scenepack.ScenePackCurrentGenerationV3
import com.oxygen.weather.timeline.presentation.CatalogDiagnosticPresentation
import com.oxygen.weather.timeline.presentation.CatalogTimelineScenePresentation
import java.util.ServiceLoader

/** Optional build-variant behavior. Release has no provider; debug behavior stays out of main DEX. */
interface ActivityVariantDelegate {
    fun onMainActivityCreated(host: Host, intent: Intent): Boolean = false
    fun onMainActivityNewIntent(host: Host, intent: Intent): Boolean = false
    fun onCatalogActivationState(host: Host, state: CatalogActivationState) = Unit
    fun catalogScenePresentation(
        host: Host,
        active: ActiveCatalogSelection,
        presentation: CatalogTimelineScenePresentation,
    ): CatalogTimelineScenePresentation = presentation
    fun createFixturePlaceSearcher(host: Host): PlaceSearcher? = null
    fun openCatalogPicker(host: Host): Boolean = false
    fun onSearchSubmission(host: Host, query: String): Boolean = false
    suspend fun beforeOrdinaryAction(host: Host) = Unit
    fun isDebugSessionActive(host: Host): Boolean = false
    fun resolveInstalledScenePack(
        host: Host,
        entry: InstalledThemeCatalogEntry,
    ): ScenePackCurrentGeneration? = null
    fun worldPackCandidateEntry(host: Host): InstalledThemeCatalogEntry? = null
    fun resolveWorldPackCandidate(
        host: Host,
        entry: InstalledThemeCatalogEntry,
    ): ScenePackCurrentGenerationV3? = null
    fun resolveWorldPackCandidateMultiPlane(
        host: Host,
        entry: InstalledThemeCatalogEntry,
    ): ScenePackCurrentGenerationMultiPlane? = resolveWorldPackCandidate(host, entry)?.let { generation ->
        ScenePackCurrentGenerationMultiPlane(
            registration = generation.registration,
            manifest = generation.manifest,
            manifestBytes = generation.manifestBytes,
            contentIdentity = generation.contentIdentity,
            resourcesByPath = generation.resourcesByPath,
        )
    }
    @Composable fun DebugSessionMenu(host: Host) = Unit
    @Composable fun MainScreenOverlay(host: Host, diagnostics: CatalogDiagnosticPresentation) = Unit

    interface Host {
        val activity: Activity
        val activityScope: LifecycleCoroutineScope
        val savedLocations: SavedLocationRepository
        val activationCoordinator: CatalogActivationCoordinator
        val debugStorageWriteAttempts: Long? get() = null
        fun setDebugRun3WorldProofMode(mode: String?) = Unit
        fun publishThemeCatalog(entries: List<InstalledThemeCatalogEntry>) = Unit
        fun restoreStartupCatalog()
        fun setDebugSessionMenuVisible(visible: Boolean) = Unit
        fun closeLocationSelector() = Unit
    }

    companion object {
        fun load(classLoader: ClassLoader): ActivityVariantDelegate? = runCatching {
            ServiceLoader.load(ActivityVariantDelegate::class.java, classLoader).firstOrNull()
        }.getOrNull()
    }
}
