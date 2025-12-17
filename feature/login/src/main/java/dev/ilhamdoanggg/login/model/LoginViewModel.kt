package dev.ilhamdoanggg.login.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.ilhamdoanggg.core.auth.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(private val authRepository: AuthRepository) : ViewModel() {

    // Backing property to avoid state updates from outside
    private val _uiState = MutableStateFlow(LoginUiState())

    // The UI collects from this StateFlow
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun login(username: String, password: String) {
        // 1. Set Loading State
        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            authRepository.login(username, password)
                .onSuccess { token ->
                    // 2. Handle Success
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isLoggedIn = true,
                            username = username
                        )
                    }
                }
                .onFailure { exception ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = exception.message ?: "Unknown error"
                        )
                    }
                }
        }
    }

    fun onLoginHandled() {
        _uiState.update { it.copy(isLoggedIn = false) }
    }
}