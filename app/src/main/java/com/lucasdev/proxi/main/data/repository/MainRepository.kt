package com.lucasdev.proxi.main.data.repository

import com.lucasdev.proxi.main.domain.model.PlaceSelected
import com.lucasdev.proxi.main.domain.model.SuggestionsResult

interface MainRepository {
    suspend fun searchPlaceWithText(placeName: String): Result<List<SuggestionsResult>?>
    suspend fun searchPlaceSelected(id: String): Result<PlaceSelected?>
}