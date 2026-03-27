package com.example.imagesearch.model.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Singleton object so Retrofit is created only once in the app
object RetrofitInstance {

    // Creates and configures a Retrofit instance
    private fun getInstance(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/") // Base URL of the API
            .addConverterFactory(GsonConverterFactory.create()) // Converts JSON response into Kotlin objects
            .build() // Builds the Retrofit instance
    }

    // Creates an implementation of all ApiServices like (get,post,delete etc.) to call API endpoints
    fun getApiServices(): ApiService {
        return getInstance().create(ApiService::class.java)
    }
}