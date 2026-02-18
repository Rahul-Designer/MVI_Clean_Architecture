package com.company.mvi_clean_architecture.data.remote

import com.company.mvi_clean_architecture.data.model.JokeDTO
import jakarta.inject.Inject

class JokeDataSourceImpl @Inject constructor(private val apiService: ApiService) : JokeDataSource {
    override suspend fun getJoke(): Result<JokeDTO> {
        try {
            val response = apiService.getJoke()
            if (response.isSuccessful){
                val body = response.body()!!
                return Result.success(body)
            }else{
                return Result.failure(Exception(response.message().toString()))
            }
        }catch (e : Exception){
            return Result.failure(e)
        }
    }
}