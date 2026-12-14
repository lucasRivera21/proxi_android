package com.lucasdev.proxi.main.domain.model

import com.mapbox.geojson.Point

sealed class MainEvent {
    data class OnChangeSearchBarText(val value: String) : MainEvent()
    data class OnSelectSuggestionPlace(val id: String) : MainEvent()

    data class OnSelectPlaceInMap(val point: Point) : MainEvent()

    data object OnClearMap : MainEvent()
}