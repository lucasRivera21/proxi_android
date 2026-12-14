package com.lucasdev.proxi.main.domain.model

sealed class MainEvent {
    data class OnChangeSearchBarText(val value: String) : MainEvent()
    data class OnSelectSuggestionPlace(
        val id: String,
        val onFinishSearch: () -> Unit
    ) : MainEvent()

    data object OnClearMap : MainEvent()
}