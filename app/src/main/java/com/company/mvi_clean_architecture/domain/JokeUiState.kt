package com.company.mvi_clean_architecture.domain

import androidx.compose.runtime.Immutable
import com.company.mvi_clean_architecture.domain.model.Joke

@Immutable
data class JokeUiState (
    val isLoading : Boolean? = false,
    val error : String = "",
    val joke : Joke? = null
)