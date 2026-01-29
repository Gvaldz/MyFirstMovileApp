package com.example.myapplication.features.rickandmorty.di

import com.example.myapplication.core.di.AppContainer
import com.example.myapplication.features.jsonplaceholder.domain.usecases.GetPostUseCase
import com.example.myapplication.features.jsonplaceholder.presentation.viewmodels.PostsViewModelFactory

class PostsModule(
    private val appContainer: AppContainer) {

    private fun provideGetPostsUseCase(): GetPostUseCase {
        return GetPostUseCase(appContainer.postsRepository)
    }

    fun provideCharactersViewModelFactory(): PostsViewModelFactory {
        return PostsViewModelFactory(
            getPostUseCase = provideGetPostsUseCase()
        )
    }
}
