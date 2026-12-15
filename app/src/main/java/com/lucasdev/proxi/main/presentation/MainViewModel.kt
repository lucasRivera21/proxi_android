package com.lucasdev.proxi.main.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lucasdev.proxi.core.domain.model.Coordinate
import com.lucasdev.proxi.core.domain.model.UiState
import com.lucasdev.proxi.main.domain.model.MainEvent
import com.lucasdev.proxi.main.domain.model.MainState
import com.lucasdev.proxi.main.domain.use_case.GetPlaceSelectedUseCase
import com.lucasdev.proxi.main.domain.use_case.GetPlaceWithTextUseCase
import com.mapbox.geojson.Point
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

private const val TAG = "MainViewModel"

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getPlaceWithTextUseCase: GetPlaceWithTextUseCase,
    private val getPlaceSelectedUseCase: GetPlaceSelectedUseCase
) :
    ViewModel() {
    private val _state =
        MutableStateFlow(
            MainState(
                searchBarText = "",
                searchBarUiState = UiState.Initial,
                isSearching = false,
                placeName = null,
                coordinateSelected = null,
                radius = 500f
            )
        )
    val state = _state.asStateFlow()

    private var searchPlaceWithTextJob: Job? = null

    fun onEvent(event: MainEvent) {
        when (event) {
            is MainEvent.OnChangeSearchBarText -> onChangeSearchBarText(event.value)
            is MainEvent.OnSelectSuggestionPlace -> onSelectSuggestionPlace(event.id)
            MainEvent.OnClearMap -> onClearMap()
            is MainEvent.OnSelectPlaceInMap -> onSelectPlaceInMap(event.point)
            is MainEvent.OnChangeRadius -> onChangeRadius(event.value)
        }
    }

    private fun onChangeSearchBarText(value: String) {
        _state.update { it.copy(searchBarText = value) }

        searchPlaceWithTextJob?.cancel()

        val query = value.trim()
        if (query.length < 3) {
            _state.update { it.copy(searchBarUiState = UiState.Initial) }
            return
        }

        searchPlaceWithText(query)
    }

    private fun searchPlaceWithText(query: String) {
        searchPlaceWithTextJob = viewModelScope.launch(Dispatchers.IO) {
            _state.update { it.copy(searchBarUiState = UiState.Loading) }
            delay(300.milliseconds)

            val result = getPlaceWithTextUseCase.invoke(placeName = query)

            if (result.isFailure) {
                _state.update { it.copy(searchBarUiState = UiState.Error()) }
                Log.d(TAG, "error: ${result.getOrNull()}")
                return@launch
            }

            Log.d(TAG, "result: $result")
            _state.update { it.copy(searchBarUiState = UiState.Success(result.getOrNull())) }
        }
    }

    private fun onSelectSuggestionPlace(id: String) {
        _state.update { it.copy(searchBarUiState = UiState.Initial, isSearching = true) }

        viewModelScope.launch(Dispatchers.IO) {
            val result = getPlaceSelectedUseCase.invoke(id)
            Log.d(TAG, "result: $result")
            if (result.isFailure) {
                _state.update { it.copy(isSearching = false) }
                return@launch
            }

            val coordinate = result.getOrNull()?.coordinate
            val placeName = result.getOrNull()?.name

            if (coordinate == null) {
                _state.update { it.copy(isSearching = false) }
                return@launch
            }

            _state.update {
                it.copy(
                    isSearching = false,
                    coordinateSelected = coordinate,
                    placeName = placeName
                )
            }
        }
    }

    private fun onSelectPlaceInMap(point: Point) {
        _state.update {
            it.copy(
                coordinateSelected = Coordinate(
                    lat = point.latitude(),
                    lng = point.longitude()
                )
            )
        }
    }

    private fun onChangeRadius(value: Float) {
        _state.update { it.copy(radius = value) }
    }

    private fun onClearMap() {
        _state.update {
            it.copy(
                searchBarText = "",
                coordinateSelected = null,
                searchBarUiState = UiState.Initial
            )
        }
    }
}