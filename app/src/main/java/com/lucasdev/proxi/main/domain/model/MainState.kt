package com.lucasdev.proxi.main.domain.model

import com.lucasdev.proxi.core.domain.model.Coordinate
import com.lucasdev.proxi.core.domain.model.UiState

data class MainState(
    val searchBarText: String,
    val searchBarUiState: UiState,
    val isSearching: Boolean,
    val placeName: String?,
    val coordinateSelected: Coordinate?,
    val radius: Float
)