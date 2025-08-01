package com.example.retrofit

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.POST


interface ApiService {
    @GET("posts")
    fun get(): Call<List<POST>>
}