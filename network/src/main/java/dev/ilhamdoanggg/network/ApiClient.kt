package dev.ilhamdoanggg.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private const val BASE_URI = "https://fakestoreapi.com/"

    private val client by lazy { OkHttpClient.Builder().addInterceptor( HttpLoggingInterceptor().apply { level=
        HttpLoggingInterceptor.Level.BODY } ).build()
    }

    val fakeStoreApi : FakeStoreApi by lazy { Retrofit.Builder().baseUrl(BASE_URI).client(client).addConverterFactory(
        GsonConverterFactory.create()).build().create(FakeStoreApi::class.java) }
}