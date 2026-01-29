package com.example.myapplication.core.network
import com.example.myapplication.features.jsonplaceholder.domain.entities.Post
import com.example.myapplication.features.rickandmorty.data.datasources.remote.model.PostsDto
import com.example.myapplication.features.rickandmorty.data.datasources.remote.model.PostsResponse
import retrofit2.http.GET


interface JsonplaceholderAPi {
    @GET("posts")
    suspend fun getPosts(): List<PostsDto>
}