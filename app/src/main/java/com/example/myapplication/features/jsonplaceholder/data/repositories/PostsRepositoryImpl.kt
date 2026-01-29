package com.example.myapplication.features.rickandmorty.data.repositories

import com.example.myapplication.core.network.JsonplaceholderAPi
import com.example.myapplication.features.jsonplaceholder.data.datasources.remote.mapper.toDomain
import com.example.myapplication.features.jsonplaceholder.domain.entities.Post
import com.example.myapplication.features.jsonplaceholder.domain.repositories.PostsRepository

class PostsRepositoryImpl(
    private val api: JsonplaceholderAPi
) : PostsRepository {

    override suspend fun getPosts(): List<Post> {
        val response = api.getPosts()
        return response.map { it.toDomain() }
    }
}