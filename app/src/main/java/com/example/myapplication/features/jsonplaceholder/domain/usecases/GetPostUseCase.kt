package com.example.myapplication.features.jsonplaceholder.domain.usecases

import com.example.myapplication.features.jsonplaceholder.domain.entities.Post
import com.example.myapplication.features.jsonplaceholder.domain.repositories.PostsRepository

class GetPostUseCase (private val repository: PostsRepository
) {

    suspend operator fun invoke(): Result<List<Post>> {
        return try {
            val posts = repository.getPosts()

            val filteredPosts = posts.filter { it.title.isNotBlank() }

            if (filteredPosts.isEmpty()) {
                Result.failure(Exception("No se encontraron personajes válidos"))
            } else {
                Result.success(filteredPosts)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}