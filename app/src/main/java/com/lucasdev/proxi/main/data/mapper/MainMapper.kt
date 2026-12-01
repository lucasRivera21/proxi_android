package com.lucasdev.proxi.main.data.mapper

import com.lucasdev.proxi.core.domain.model.Coordinate
import com.lucasdev.proxi.main.domain.model.PlaceSelected
import com.lucasdev.proxi.main.domain.model.SuggestionsResult
import com.mapbox.search.autocomplete.PlaceAutocompleteResult
import com.mapbox.search.autocomplete.PlaceAutocompleteSuggestion

fun PlaceAutocompleteSuggestion.toDomain(id: String) =
    SuggestionsResult(id = id, name = name, address = formattedAddress, coordinate = coordinate)

fun PlaceAutocompleteResult.toDomain() =
    PlaceSelected(
        name = name,
        address = address?.formattedAddress,
        coordinate = Coordinate(
            lat = coordinate.latitude(),
            lng = coordinate.longitude()
        )
    )