package com.lucasdev.proxi.main.data.mapper

import com.lucasdev.proxi.main.domain.model.SuggestionsResult
import com.mapbox.search.autocomplete.PlaceAutocompleteSuggestion

fun PlaceAutocompleteSuggestion.toDomain() =
    SuggestionsResult(name = name, address = formattedAddress, coordinate = coordinate)