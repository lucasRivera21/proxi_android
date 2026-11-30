package com.lucasdev.proxi.main.domain.model

import com.mapbox.geojson.Point

data class SuggestionsResult(val name: String, val address: String?, val coordinate: Point?)
