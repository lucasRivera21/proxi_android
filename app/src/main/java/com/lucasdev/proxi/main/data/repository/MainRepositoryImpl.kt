package com.lucasdev.proxi.main.data.repository

import android.util.Log
import com.lucasdev.proxi.main.data.mapper.toDomain
import com.lucasdev.proxi.main.domain.model.PlaceSelected
import com.lucasdev.proxi.main.domain.model.SuggestionsResult
import com.mapbox.search.autocomplete.PlaceAutocomplete
import com.mapbox.search.autocomplete.PlaceAutocompleteSuggestion
import javax.inject.Inject
import javax.inject.Singleton

private const val TAG = "MainRepositoryImpl"

@Singleton
class MainRepositoryImpl @Inject constructor(private val placeAutocomplete: PlaceAutocomplete) :
    MainRepository {
    private var lastSuggestionList: MutableMap<String, PlaceAutocompleteSuggestion> = mutableMapOf()

    override suspend fun searchPlaceWithText(placeName: String): Result<List<SuggestionsResult>?> {
        return try {
            val result = placeAutocomplete.suggestions(placeName)

            lastSuggestionList.clear()

            val suggestionList = result.value?.mapIndexed { index, suggestion ->
                val id = index.toString()
                lastSuggestionList[id] = suggestion
                suggestion.toDomain(id)
            }
            Result.success(suggestionList)
        } catch (e: Exception) {
            Log.e(TAG, "Error to get place with text: $e")
            Result.failure(e)
        }
    }

    override suspend fun searchPlaceSelected(id: String): Result<PlaceSelected?> {
        try {
            val placeAutocompleteSuggestion = lastSuggestionList[id] ?: return Result.success(null)

            val response = placeAutocomplete.select(placeAutocompleteSuggestion)

            return Result.success(response.value?.toDomain())
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}