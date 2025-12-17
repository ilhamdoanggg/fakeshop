package dev.ilhamdoanggg.network.repository.auth

import dev.ilhamdoanggg.core.auth.AuthRepository
import dev.ilhamdoanggg.network.ApiClient
import dev.ilhamdoanggg.network.model.LoginRequest

class FakeAuthRepository : AuthRepository {

    override suspend fun login(
        username: String,
        password: String
    ): Result<String> = runCatching {
        val response = ApiClient.fakeStoreApi.login(
            LoginRequest(username, password)
        )
        response.token
    }
}