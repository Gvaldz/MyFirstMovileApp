package com.example.myapplication.features.rickandmorty.data.datasources.remote.model

data class PostsResponse(
    val results: List<PostsDto>
)

data class PostsDto(
    val userId: Int,
    val title: String,
    val body: String
)