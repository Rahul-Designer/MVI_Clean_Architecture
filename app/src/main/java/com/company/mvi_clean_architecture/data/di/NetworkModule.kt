package com.company.mvi_clean_architecture.data.di

import com.company.mvi_clean_architecture.data.remote.ApiService
import com.company.mvi_clean_architecture.data.remote.JokeDataSource
import com.company.mvi_clean_architecture.data.remote.JokeDataSourceImpl
import com.company.mvi_clean_architecture.data.repository.JokeRepositoryImpl
import com.company.mvi_clean_architecture.domain.repository.JokeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://official-joke-api.appspot.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideJokeDataSource(apiService: ApiService): JokeDataSource {
        return JokeDataSourceImpl(apiService)
    }

    @Provides
    @Singleton
    fun provideJokeRepository(dataSource: JokeDataSource): JokeRepository {
        return JokeRepositoryImpl(dataSource)
    }
}


