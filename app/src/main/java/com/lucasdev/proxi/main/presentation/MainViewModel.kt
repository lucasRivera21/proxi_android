package com.lucasdev.proxi.main.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lucasdev.proxi.core.domain.model.UiState
import com.lucasdev.proxi.main.domain.model.MainEvent
import com.lucasdev.proxi.main.domain.model.MainState
import com.lucasdev.proxi.main.domain.use_case.GetPlaceWithTextUseCase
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
class MainViewModel @Inject constructor(private val getPlaceWithTextUseCase: GetPlaceWithTextUseCase) :
    ViewModel() {
    private val _state =
        MutableStateFlow(MainState(searchBarText = "", searchBarUiState = UiState.Initial))
    val state = _state.asStateFlow()

    private var searchPlaceWithTextJob: Job? = null

    fun onEvent(event: MainEvent) {
        when (event) {
            is MainEvent.OnChangeSearchBarText -> onChangeSearchBarText(event.value)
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
}