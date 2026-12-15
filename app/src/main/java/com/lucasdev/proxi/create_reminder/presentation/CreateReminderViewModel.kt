package com.lucasdev.proxi.create_reminder.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.lucasdev.proxi.create_reminder.domain.models.CreateReminderEvent
import com.lucasdev.proxi.create_reminder.domain.models.CreateReminderState
import com.lucasdev.proxi.navigation.CreateReminderRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CreateReminderViewModel @Inject constructor(savedStateHandle: SavedStateHandle) :
    ViewModel() {
    private val route = savedStateHandle.toRoute<CreateReminderRoute>()

    private val _state =
        MutableStateFlow(CreateReminderState(title = "", description = "", isLoading = false))
    val state = _state.asStateFlow()

    fun onEvent(event: CreateReminderEvent) {
        when (event) {
            is CreateReminderEvent.OnChangeDescription -> onChangeDescription(event.value)
            is CreateReminderEvent.OnChangeTitle -> onChangeTitle(event.value)
        }
    }

    private fun onChangeTitle(value: String) {
        _state.update { it.copy(title = value) }
    }

    private fun onChangeDescription(value: String) {
        _state.update { it.copy(description = value) }
    }
}