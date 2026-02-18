package com.company.mvi_clean_architecture.domain.useCases

import com.company.mvi_clean_architecture.domain.repository.JokeRepository
import jakarta.inject.Inject

class GetJokeUseCase @Inject constructor(private val jokeRepository: JokeRepository) {
    suspend operator fun invoke() = jokeRepository.getJoke()

}