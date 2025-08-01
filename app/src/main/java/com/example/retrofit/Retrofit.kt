package com.example.retrofit

import android.content.Context
import androidx.compose.runtime.Composable
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.http.POST

@Composable
fun Retrofit(context: Context){
    RetrofitClient.apiService.get().enqueue(object : Callback<List<POST>>{
        override fun onResponse(call: Call<List<POST>?>, response: Response<List<POST>?>
        ) {
            TODO("Not yet implemented")
        }

        override fun onFailure(call: Call<List<POST>?>, t: Throwable) {
            TODO("Not yet implemented")
        }
    })
}