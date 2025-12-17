package dev.ilhamdoanggg.network

import dev.ilhamdoanggg.network.model.LoginRequest
import dev.ilhamdoanggg.network.model.LoginResponse
import retrofit2.http.*

interface FakeStoreApi {
    @POST("auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): LoginResponse
}