package com.lucasdev.proxi.main.presentation

import androidx.lifecycle.ViewModel
import com.lucasdev.proxi.main.domain.model.MainEvent
import com.lucasdev.proxi.main.domain.model.MainState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() :
    ViewModel() {
    private val _state = MutableStateFlow(MainState(searchBarText = ""))
    val state = _state.asStateFlow()

    fun onEvent(event: MainEvent) {
        when (event) {
            is MainEvent.OnChangeSearchBarText -> onChangeSearchBarText(event.value)
        }
    }

    private fun onChangeSearchBarText(value: String) {
        _state.update { it.copy(searchBarText = value) }
    }
}