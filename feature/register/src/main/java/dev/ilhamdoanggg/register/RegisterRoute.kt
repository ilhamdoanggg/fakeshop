package dev.ilhamdoanggg.register

import androidx.compose.runtime.Composable

@Composable
fun RegisterRoute(
    onRegisterSuccess: () -> Unit,
    onLoginClick: () -> Unit
) {
    RegisterScreen(
        onRegisterSuccess = onRegisterSuccess,
        onLoginClick = onLoginClick
    )
}