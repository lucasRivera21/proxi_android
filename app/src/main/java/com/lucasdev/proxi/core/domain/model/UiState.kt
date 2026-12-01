package com.lucasdev.proxi.core.domain.model

sealed class UiState {
    data class Success<T>(val data: T) : UiState()
    data class Error(val message: String? = null) : UiState()
    data object Loading : UiState()
    data object Initial : UiState()
}