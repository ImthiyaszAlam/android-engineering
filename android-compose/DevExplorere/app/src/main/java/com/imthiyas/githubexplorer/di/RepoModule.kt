package com.imthiyas.githubexplorer.di

import com.imthiyas.githubexplorer.data.impl.GithubRepositoryImpl
import com.imthiyas.githubexplorer.data.repository.GithubRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepoModule {

    @Binds
    @Singleton
    abstract fun bindGithubRepository(
        impl: GithubRepositoryImpl
    ): GithubRepository

}