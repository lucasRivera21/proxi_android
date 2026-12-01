package com.lucasdev.proxi.main.domain.use_case

import com.lucasdev.proxi.main.data.repository.MainRepository
import com.lucasdev.proxi.main.domain.model.PlaceSelected
import javax.inject.Inject

class GetPlaceSelectedUseCase @Inject constructor(private val mainRepository: MainRepository) {
    suspend operator fun invoke(id: String): Result<PlaceSelected?> {
        return mainRepository.searchPlaceSelected(id)
    }
}