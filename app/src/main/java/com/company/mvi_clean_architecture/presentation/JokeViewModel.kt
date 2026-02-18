package com.company.mvi_clean_architecture.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.company.mvi_clean_architecture.domain.useCases.GetJokeUseCase
import com.company.mvi_clean_architecture.domain.JokeAction
import com.company.mvi_clean_architecture.domain.JokeIntent
import com.company.mvi_clean_architecture.domain.JokeResult
import com.company.mvi_clean_architecture.domain.JokeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class JokeViewModel @Inject constructor(private val getJokeUseCase: GetJokeUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow<JokeUiState>(JokeUiState())
    val uiState: StateFlow<JokeUiState> = _uiState

    init {
        onIntent(JokeIntent.GetJoke)
    }

    fun onIntent(intent: JokeIntent) {
        when (intent) {
            is JokeIntent.GetJoke -> handleAction(JokeAction.GetJoke)
        }
    }

    private fun handleAction(action: JokeAction) {
        when (action) {
            is JokeAction.GetJoke -> {
                viewModelScope.launch {
                    reduce(JokeResult.Loading)
                    getJokeUseCase()
                        .onSuccess { joke ->
                            reduce(JokeResult.Success(joke))
                        }
                        .onFailure { exception ->
                            reduce(JokeResult.Error(exception.message ?: "Unknown error"))
                        }
                }
            }
        }

    }
    fun reduce(result: JokeResult) {
        when (result) {
            is JokeResult.Loading -> _uiState.update { it.copy(error = "", isLoading = true) }
            is JokeResult.Success -> _uiState.update { it.copy(joke = result.joke, isLoading = false) }
            is JokeResult.Error -> _uiState.update { it.copy(error = result.message, isLoading = false) }
        }
    }
}