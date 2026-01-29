package com.example.myapplication.features.jsonplaceholder.presentation.screens

import com.example.myapplication.features.jsonplaceholder.domain.entities.Post

data class PostUiState(
    val isLoading: Boolean = false,
    val posts: List<Post> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)