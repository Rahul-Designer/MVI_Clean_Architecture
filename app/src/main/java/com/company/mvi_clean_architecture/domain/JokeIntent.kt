package com.company.mvi_clean_architecture.domain

import com.company.mvi_clean_architecture.domain.model.Joke

sealed interface JokeIntent {
    data object GetJoke : JokeIntent
}

sealed interface JokeAction {
    data object GetJoke : JokeAction
}

sealed interface JokeResult {
    data object Loading : JokeResult
    data class Success(val joke: Joke) : JokeResult
    data class Error(val message: String) : JokeResult
}