package com.lucasdev.proxi.main.domain.model

import com.mapbox.geojson.Point

data class SuggestionsResult(
    val id: String,
    val name: String,
    val address: String?,
    val coordinate: Point?
)
