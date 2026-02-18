package com.company.mvi_clean_architecture.domain.repository

import com.company.mvi_clean_architecture.domain.model.Joke

interface JokeRepository {
    suspend fun getJoke() : Result<Joke>
}