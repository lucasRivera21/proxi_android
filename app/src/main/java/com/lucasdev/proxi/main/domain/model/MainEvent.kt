package com.lucasdev.proxi.main.domain.model

sealed class MainEvent {
    data class OnChangeSearchBarText(val value: String) : MainEvent()
}