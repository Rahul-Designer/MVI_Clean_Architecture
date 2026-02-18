package com.company.mvi_clean_architecture.data.repository

import com.company.mvi_clean_architecture.data.remote.JokeDataSource
import com.company.mvi_clean_architecture.domain.model.Joke
import com.company.mvi_clean_architecture.domain.repository.JokeRepository
import jakarta.inject.Inject

class JokeRepositoryImpl @Inject constructor(private val dataSource: JokeDataSource) :
    JokeRepository {
    override suspend fun getJoke(): Result<Joke> {
        return dataSource.getJoke().map { jokeDTO ->
            Joke(
                id = jokeDTO.id,
                punchline = jokeDTO.punchline,
                setup = jokeDTO.setup,
                type = jokeDTO.type
            )
        }
    }
}