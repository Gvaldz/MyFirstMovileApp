package com.example.myapplication.core.di

import android.content.Context
import com.example.myapplication.core.network.JsonplaceholderAPi
import com.example.myapplication.features.jsonplaceholder.domain.repositories.PostsRepository
import com.example.myapplication.features.rickandmorty.data.repositories.PostsRepositoryImpl
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://jsonplaceholder.typicode.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val jsonplaceholderAPi: JsonplaceholderAPi by lazy {
        retrofit.create(JsonplaceholderAPi::class.java)
    }

    val postsRepository: PostsRepository by lazy {
        PostsRepositoryImpl(jsonplaceholderAPi)
    }
}