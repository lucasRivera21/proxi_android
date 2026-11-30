package com.lucasdev.proxi.main.data.repository

import android.util.Log
import com.lucasdev.proxi.main.data.mapper.toDomain
import com.lucasdev.proxi.main.domain.model.SuggestionsResult
import com.mapbox.search.autocomplete.PlaceAutocomplete
import javax.inject.Inject

private const val TAG = "MainRepositoryImpl"

class MainRepositoryImpl @Inject constructor(private val placeAutocomplete: PlaceAutocomplete) :
    MainRepository {
    override suspend fun searchPlaceWithText(placeName: String): Result<List<SuggestionsResult>?> {
        return try {
            val result = placeAutocomplete.suggestions(placeName)
            val suggestionList = result.value?.map { suggestion ->
                suggestion.toDomain()
            }
            Result.success(suggestionList)
        } catch (e: Exception) {
            Log.e(TAG, "Error to get place with text: $e")
            Result.failure(e)
        }
    }
}