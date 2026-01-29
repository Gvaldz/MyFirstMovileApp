package com.example.myapplication.features.jsonplaceholder.data.datasources.remote.mapper
import com.example.myapplication.features.jsonplaceholder.domain.entities.Post
import com.example.myapplication.features.rickandmorty.data.datasources.remote.model.PostsDto

fun PostsDto.toDomain(): Post {
    return Post(
        userId = this.userId,
        title = this.title,
        body = this.body
    )
}