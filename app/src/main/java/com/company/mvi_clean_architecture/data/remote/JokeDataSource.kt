package com.company.mvi_clean_architecture.data.remote

import com.company.mvi_clean_architecture.data.model.JokeDTO

interface JokeDataSource {
    suspend fun getJoke() : Result<JokeDTO>
}