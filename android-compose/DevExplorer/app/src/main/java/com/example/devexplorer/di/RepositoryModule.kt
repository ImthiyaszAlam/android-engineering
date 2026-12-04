package com.example.devexplorer.di

import com.example.devexplorer.data.repository.FollowRepository
import com.example.devexplorer.domain.FollowRepoImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindFollowRepository(
        impl: FollowRepoImpl
    ): FollowRepository
}