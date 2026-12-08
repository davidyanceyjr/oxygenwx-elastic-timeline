package com.oxygen.weather.timeline.ui

import com.oxygen.weather.timeline.data.catalog.LocationId
import com.oxygen.weather.timeline.data.catalog.CatalogLocation
import com.oxygen.weather.timeline.data.catalog.PlaceSearchCandidate
import com.oxygen.weather.timeline.data.catalog.PlaceSearchResult
import com.oxygen.weather.timeline.data.catalog.PlaceSearcher
import com.oxygen.weather.timeline.data.catalog.SavedLocation
import com.oxygen.weather.timeline.data.catalog.SavedLocationListResult
import com.oxygen.weather.timeline.data.catalog.SavedLocationRepository
import com.oxygen.weather.timeline.data.catalog.SavedLocationResult
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

sealed interface LocationSearchState {
    data object Idle : LocationSearchState
    data class Loading(val query: String) : LocationSearchState
    data class Matches(val query: String, val candidates: List<PlaceSearchCandidate>) : LocationSearchState
    data class NoMatches(val query: String) : LocationSearchState
    data class Failed(val query: String, val reason: String) : LocationSearchState
}

data class LocationSelectorState(
    val query: String = "",
    val search: LocationSearchState = LocationSearchState.Idle,
    val saved: List<SavedLocation>? = null,
    val selectedId: LocationId? = null,
    val savedLoading: Boolean = false,
    val pendingRemoval: SavedLocation? = null,
    val message: String? = null,
    val messageIsError: Boolean = false,
)

/** Thin persistence boundary keeps the interaction state independently testable. */
interface LocationSelectorStore {
    suspend fun list(): SavedLocationListResult
    suspend fun restore(): SavedLocationResult
    suspend fun add(candidate: PlaceSearchCandidate): SavedLocationResult
    suspend fun select(id: LocationId): SavedLocationResult
    suspend fun remove(id: LocationId): SavedLocationResult
}

class RepositoryLocationSelectorStore(private val repository: SavedLocationRepository) : LocationSelectorStore {
    override suspend fun list() = repository.list()
    override suspend fun restore() = repository.restore()
    override suspend fun add(candidate: PlaceSearchCandidate) = repository.add(candidate)
    override suspend fun select(id: LocationId) = repository.select(id)
    override suspend fun remove(id: LocationId) = repository.remove(id)
}

/** Latest-query-wins controller for manual search and local saved-location actions. */
class LocationSelectorController(
    private val scope: CoroutineScope,
    private val searcher: PlaceSearcher,
    private val store: LocationSelectorStore,
    private val onSearchSubmission: (String) -> Boolean = { false },
    private val beforeSelection: suspend () -> Unit = {},
    private val onCommittedSelection: (SavedLocation) -> Unit = {},
    private val onSelectionCompleted: () -> Unit = {},
    private val onTransientView: (CatalogLocation, String, String, Int?) -> Unit = { _, _, _, _ -> },
    private val preserveSubmittedSetWhileEditing: Boolean = false,
    private val resetSearchAfterResultSelection: Boolean = false,
) {
    private val mutableState = MutableStateFlow(LocationSelectorState())
    val state: StateFlow<LocationSelectorState> = mutableState.asStateFlow()

    private var searchJob: Job? = null
    private var savedJob: Job? = null
    private var searchGeneration = 0
    private var savedGeneration = 0
    private val selectionMutex = Mutex()
    private var selectionGeneration = 0L

    fun open() {
        refreshSnapshot()
    }

    fun close() {
        searchGeneration++
        searchJob?.cancel()
        searchJob = null
        savedGeneration++
        savedJob?.cancel()
        savedJob = null
        mutableState.value = mutableState.value.copy(search = LocationSearchState.Idle, pendingRemoval = null)
    }

    fun editQuery(value: String) {
        if (!preserveSubmittedSetWhileEditing) {
            searchGeneration++
            searchJob?.cancel()
            searchJob = null
            mutableState.value = mutableState.value.copy(
                query = value,
                search = LocationSearchState.Idle,
                message = null,
            )
            return
        }
        if (value.isBlank()) {
            searchGeneration++
            searchJob?.cancel()
            searchJob = null
            mutableState.value = mutableState.value.copy(
                query = value,
                search = LocationSearchState.Idle,
                message = null,
            )
        } else {
            // The visible rail belongs to the last submitted query. Editing a new
            // query does not replace that set or cancel its in-flight request.
            mutableState.value = mutableState.value.copy(query = value, message = null)
        }
    }

    fun submitSearch() {
        val query = mutableState.value.query.trim()
        if (query.isEmpty()) {
            searchGeneration++
            searchJob?.cancel()
            searchJob = null
            mutableState.value = mutableState.value.copy(
                search = LocationSearchState.Idle,
                message = null,
            )
            return
        }
        searchGeneration++
        val generation = searchGeneration
        searchJob?.cancel()
        searchJob = null
        if (onSearchSubmission(query)) {
            mutableState.value = mutableState.value.copy(search = LocationSearchState.Idle, message = null)
            return
        }
        mutableState.value = mutableState.value.copy(search = LocationSearchState.Loading(query), message = null)
        searchJob = scope.launch {
            try {
                val result = withContext(Dispatchers.IO) { searcher.search(query) }
                if (generation != searchGeneration) return@launch
                mutableState.value = mutableState.value.copy(search = when (result) {
                    is PlaceSearchResult.Matches -> LocationSearchState.Matches(query, result.candidates)
                    PlaceSearchResult.NoMatches -> LocationSearchState.NoMatches(query)
                    is PlaceSearchResult.Failure -> LocationSearchState.Failed(query, failureText(result))
                })
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                if (generation == searchGeneration) {
                    mutableState.value = mutableState.value.copy(
                        search = LocationSearchState.Failed(query, error.message ?: "Search could not be completed."),
                    )
                }
            }
        }
    }

    fun retrySearch() = submitSearch()

    /** Hand a canonical result to the transient catalog path without touching the location store. */
    fun viewCandidate(candidate: PlaceSearchCandidate) {
        val canonicalId = candidate.canonicalPlaceId
        if (canonicalId == null) {
            announce("This result cannot be viewed because it has no stable location identity.")
            return
        }
        onTransientView(
            candidate.toCatalogLocation(LocationId(canonicalId.value)),
            candidate.name,
            candidate.sceneDisplayLabel,
            candidate.population,
        )
    }

    fun add(candidate: PlaceSearchCandidate) {
        scope.launch {
            try {
                when (val result = withContext(Dispatchers.IO) { store.add(candidate) }) {
                    is SavedLocationResult.Added -> {
                        mutableState.value = mutableState.value.copy(message = "${result.location.candidate.name} saved.", messageIsError = false)
                        refreshSnapshot(preserveMessage = true)
                    }
                    is SavedLocationResult.AlreadySaved -> {
                        mutableState.value = mutableState.value.copy(message = "${result.location.candidate.name} is already saved.", messageIsError = false)
                        refreshSnapshot(preserveMessage = true)
                    }
                    SavedLocationResult.MissingCanonicalId -> announce("This result cannot be saved because it has no stable location identity.")
                    is SavedLocationResult.PointConflict -> announce("This location ID already has different coordinates or timezone; the saved point was kept.")
                    SavedLocationResult.MalformedRecord -> announce("Saved location data is invalid. No changes were made.")
                    else -> announce("The location could not be saved.")
                }
            } catch (cancelled: CancellationException) { throw cancelled }
            catch (error: Exception) { announce("Save failed: ${error.message ?: "storage error"}") }
        }
    }

    /** Saves a search result if needed, persists it as selected, then hands it to the main view. */
    fun selectCandidate(candidate: PlaceSearchCandidate) {
        val generation = ++selectionGeneration
        scope.launch {
            selectionMutex.withLock {
                try {
                    beforeSelection()
                    val location = when (val result = withContext(Dispatchers.IO) { store.add(candidate) }) {
                        is SavedLocationResult.Added -> result.location
                        is SavedLocationResult.AlreadySaved -> result.location
                        SavedLocationResult.MissingCanonicalId -> {
                            announce("This result cannot be selected because it has no stable location identity.")
                            return@withLock
                        }
                        is SavedLocationResult.PointConflict -> {
                            announce("This location ID already has different coordinates or timezone; the saved point was kept.")
                            return@withLock
                        }
                        SavedLocationResult.MalformedRecord -> {
                            announce("Saved location data is invalid. Selection was not changed.")
                            return@withLock
                        }
                        else -> {
                            announce("The location could not be saved.")
                            return@withLock
                        }
                    }
                    persistSelection(location, generation)
                } catch (cancelled: CancellationException) { throw cancelled }
                catch (error: Exception) { announce("Selection failed: ${error.message ?: "storage error"}") }
            }
        }
    }

    fun select(location: SavedLocation) {
        val generation = ++selectionGeneration
        scope.launch {
            selectionMutex.withLock {
                try {
                    beforeSelection()
                    val result = withContext(Dispatchers.IO) { store.select(location.location.id) }
                    when (result) {
                        is SavedLocationResult.Selected -> {
                            val selected = result.location
                            selected?.let(onCommittedSelection)
                            if (generation == selectionGeneration) mutableState.value = mutableState.value.copy(
                                selectedId = selected?.location?.id,
                                message = selected?.let { "${it.candidate.name} selected. Loading its forecast catalog." }
                                    ?: "No location is selected.",
                                messageIsError = false,
                            )
                            // Keep the rail visible so its newly current place can be seen in green.
                        }
                        SavedLocationResult.MissingLocation -> if (generation == selectionGeneration)
                            announce("That saved location is no longer available. Refresh and try again.")
                        SavedLocationResult.MalformedRecord -> if (generation == selectionGeneration)
                            announce("Saved location data is invalid. Selection was not changed.")
                        else -> if (generation == selectionGeneration) announce("The location could not be selected.")
                    }
                } catch (cancelled: CancellationException) { throw cancelled }
                catch (error: Exception) { if (generation == selectionGeneration) announce("Selection failed: ${error.message ?: "storage error"}") }
            }
        }
    }

    private suspend fun persistSelection(location: SavedLocation, generation: Long) {
        when (val result = withContext(Dispatchers.IO) { store.select(location.location.id) }) {
            is SavedLocationResult.Selected -> {
                    val selected = result.location
                    if (selected != null) {
                        onCommittedSelection(selected)
                        if (generation == selectionGeneration) {
                            val current = mutableState.value
                            mutableState.value = current.copy(
                                selectedId = selected.location.id,
                                query = if (resetSearchAfterResultSelection) "" else current.query,
                                search = if (resetSearchAfterResultSelection) LocationSearchState.Idle else current.search,
                                message = "${selected.candidate.name} selected. Loading its forecast catalog.",
                                messageIsError = false,
                            )
                        }
                        refreshSnapshot(preserveMessage = true)
                        onSelectionCompleted()
                }
            }
            SavedLocationResult.MissingLocation -> if (generation == selectionGeneration)
                announce("That saved location could not be selected. Refresh and try again.")
            SavedLocationResult.MalformedRecord -> if (generation == selectionGeneration)
                announce("Saved location data is invalid. Selection was not changed.")
            else -> if (generation == selectionGeneration) announce("The location could not be selected.")
        }
    }

    fun requestRemoval(location: SavedLocation) {
        mutableState.value = mutableState.value.copy(pendingRemoval = location, message = null)
    }

    fun cancelRemoval() {
        mutableState.value = mutableState.value.copy(pendingRemoval = null)
    }

    fun confirmRemoval() {
        val location = mutableState.value.pendingRemoval ?: return
        mutableState.value = mutableState.value.copy(pendingRemoval = null)
        scope.launch {
            try {
                when (withContext(Dispatchers.IO) { store.remove(location.location.id) }) {
                    SavedLocationResult.Removed -> {
                        mutableState.value = mutableState.value.copy(message = "${location.candidate.name} removed.", messageIsError = false)
                        refreshSnapshot(preserveMessage = true)
                    }
                    SavedLocationResult.NoMutation -> announce("The saved location was not removed. Refresh and try again.")
                    SavedLocationResult.MalformedRecord -> announce("Saved location data is invalid. No changes were made.")
                    else -> announce("The saved location could not be removed.")
                }
            } catch (cancelled: CancellationException) { throw cancelled }
            catch (error: Exception) { announce("Removal failed: ${error.message ?: "storage error"}") }
        }
    }

    fun refreshSnapshot(preserveMessage: Boolean = false) {
        savedGeneration++
        val generation = savedGeneration
        savedJob?.cancel()
        val previous = mutableState.value
        mutableState.value = previous.copy(
            savedLoading = true,
            message = if (preserveMessage) previous.message else null,
            messageIsError = if (preserveMessage) previous.messageIsError else false,
        )
        savedJob = scope.launch {
            try {
                val list = withContext(Dispatchers.IO) { store.list() }
                val selection = withContext(Dispatchers.IO) { store.restore() }
                if (generation != savedGeneration) return@launch
                if (list is SavedLocationListResult.Locations && selection is SavedLocationResult.Selected) {
                    val selected = selection.location?.location?.id
                    val validSelection = selected?.takeIf { id -> list.values.any { it.location.id == id } }
                    mutableState.value = mutableState.value.copy(
                        saved = list.values,
                        selectedId = validSelection,
                        savedLoading = false,
                    )
                } else {
                    val detail = if (list is SavedLocationListResult.MalformedRecord || selection is SavedLocationResult.MalformedRecord)
                        "Saved location data is invalid." else "Saved locations could not be refreshed."
                    val reason = if (mutableState.value.saved == null) "$detail Retry to check again."
                        else "$detail Your last known list is still shown."
                    mutableState.value = mutableState.value.copy(savedLoading = false, message = reason, messageIsError = true)
                }
            } catch (cancelled: CancellationException) { throw cancelled }
            catch (error: Exception) {
                if (generation == savedGeneration) {
                    mutableState.value = mutableState.value.copy(
                        savedLoading = false,
                        message = "Saved locations could not be refreshed: ${error.message ?: "storage error"}",
                        messageIsError = true,
                    )
                }
            }
        }
    }

    private fun announce(message: String) {
        mutableState.value = mutableState.value.copy(message = message, messageIsError = true)
    }

    private fun failureText(failure: PlaceSearchResult.Failure): String = when (failure.reason) {
        PlaceSearchResult.Failure.Reason.INVALID_QUERY -> "Enter a longer search term and try again."
        PlaceSearchResult.Failure.Reason.TIMEOUT -> "Search timed out. Check your connection and retry."
        PlaceSearchResult.Failure.Reason.CONNECTIVITY -> "Could not connect. Check your connection and retry."
        PlaceSearchResult.Failure.Reason.HTTP,
        PlaceSearchResult.Failure.Reason.INVALID_RESPONSE,
        PlaceSearchResult.Failure.Reason.OVERSIZED_RESPONSE -> "Search service could not complete the request. Retry or edit the query."
    }
}
