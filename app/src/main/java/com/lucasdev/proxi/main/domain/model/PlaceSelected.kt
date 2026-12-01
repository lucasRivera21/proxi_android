package com.lucasdev.proxi.main.domain.model

import com.lucasdev.proxi.core.domain.model.Coordinate

data class PlaceSelected(val name: String, val address: String?, val coordinate: Coordinate)
