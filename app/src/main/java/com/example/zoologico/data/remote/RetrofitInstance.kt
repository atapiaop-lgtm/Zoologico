package com.example.zoologico.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.zoologico.data.remote.api.ZooApi

object RetrofitInstance {

    private const val BASE_URL = "https://zoo-api.vercel.app/"

    val api: ZooApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ZooApi::class.java)
    }
}