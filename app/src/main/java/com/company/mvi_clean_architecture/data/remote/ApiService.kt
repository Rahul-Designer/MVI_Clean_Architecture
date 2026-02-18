package com.company.mvi_clean_architecture.data.remote

import com.company.mvi_clean_architecture.data.model.JokeDTO
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

//    http://www.official-joke-api.appspot.com/random_joke
    @GET("random_joke")
    suspend fun getJoke(): Response<JokeDTO>
}