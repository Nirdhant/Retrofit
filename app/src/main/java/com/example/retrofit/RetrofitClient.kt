package com.example.retrofit

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.Executors

object RetrofitClient {
    private val okHttpClient = OkHttpClient.Builder().build()
    private val callBackExecutor = Executors.newSingleThreadExecutor()

    val retrofit = Retrofit.Builder()
        .baseUrl("")
        .addConverterFactory(GsonConverterFactory.create())
        .callFactory(okHttpClient)
        .callbackExecutor(callBackExecutor)
        .build()

    val apiService : ApiService = retrofit.create(ApiService::class.java)

}