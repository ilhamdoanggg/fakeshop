package dev.ilhamdoanggg.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.ilhamdoanggg.login.model.LoginViewModel

@Composable
fun LoginRoute(
    viewModel: LoginViewModel,
    onLoginSuccess: (String) -> Unit,
    onRegisterClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // 1. Navigation Logic (Reaction)
    // This watches the state. When isLoggedIn becomes true, it navigates.
    LaunchedEffect(uiState.isLoggedIn) {
        if (uiState.isLoggedIn) {
            onLoginSuccess(uiState.username)
            viewModel.onLoginHandled()
        }
    }

    // 2. Screen Render (UI)
    LoginScreen(
        isLoading = uiState.isLoading, // Fixed typo "isLoding"
        errorMessage = uiState.error,  // Pass the error message
        onLoginClick = { username, password ->
            // 3. Event Handling (Action)
            // The screen tells the ViewModel to start logging in
            viewModel.login(username, password)
        },
        onRegisterClick = onRegisterClick
    )
}