package com.lucasdev.proxi.main.domain.use_case

import com.lucasdev.proxi.main.data.repository.MainRepository
import com.lucasdev.proxi.main.domain.model.SuggestionsResult
import javax.inject.Inject

class GetPlaceWithTextUseCase @Inject constructor(private val mainRepository: MainRepository) {
    suspend operator fun invoke(placeName: String): Result<List<SuggestionsResult>?> {
        return mainRepository.searchPlaceWithText(placeName)
    }
}