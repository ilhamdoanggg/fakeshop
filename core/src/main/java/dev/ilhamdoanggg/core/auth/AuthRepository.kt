package dev.ilhamdoanggg.core.auth

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<String>
}
