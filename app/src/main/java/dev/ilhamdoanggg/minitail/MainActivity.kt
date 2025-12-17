package dev.ilhamdoanggg.minitail

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.ilhamdoanggg.core.auth.AuthRepository
import dev.ilhamdoanggg.login.LoginRoute
import dev.ilhamdoanggg.login.factory.LoginViewModelFactory
import dev.ilhamdoanggg.login.model.LoginViewModel
import dev.ilhamdoanggg.register.RegisterRoute

private const val LOGIN_ROUTE = "login"
private const val REGISTER_ROUTE = "register"

// 1. Change Home Route to accept a parameter
private const val HOME_ROUTE_BASE = "home"
private const val HOME_ROUTE = "home/{username}"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val authRepository = object : AuthRepository {
            override suspend fun login(username: String, password: String): Result<String> {
                return if (username.isNotEmpty() && password.length > 3) {
                    Result.success("fake_jwt_token")
                } else {
                    Result.failure(Exception("Invalid credentials"))
                }
            }
        }

        setContent {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = LOGIN_ROUTE
            ) {

                composable(LOGIN_ROUTE) {
                    val loginViewModel: LoginViewModel = viewModel(
                        factory = LoginViewModelFactory(authRepository)
                    )

                    LoginRoute(
                        // 2. Receive the username from LoginRoute
                        onLoginSuccess = { loggedInUser ->
                            // 3. Pass it to the Home URL
                            navController.navigate("$HOME_ROUTE_BASE/$loggedInUser") {
                                popUpTo(LOGIN_ROUTE) { inclusive = true }
                            }
                        },
                        onRegisterClick = {
                            navController.navigate(REGISTER_ROUTE)
                        },
                        viewModel = loginViewModel
                    )
                }

                composable(REGISTER_ROUTE) {
                    RegisterRoute(
                        onRegisterSuccess = {
                            navController.popBackStack()
                        },
                        onLoginClick = {
                            navController.navigate(LOGIN_ROUTE)
                        }
                    )
                }

                // 4. Define the argument here
                composable(
                    route = HOME_ROUTE,
                    arguments = listOf(navArgument("username") { type = NavType.StringType })
                ) { backStackEntry ->
                    // 5. Extract the argument
                    val username = backStackEntry.arguments?.getString("username") ?: "Guest"

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Welcome, $username!")
                    }
                }
            }
        }
    }
}