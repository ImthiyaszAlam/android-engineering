package com.imthiyas.debouncedsearch.di

import com.imthiyas.debouncedsearch.data.SearchRepoImpl
import com.imthiyas.debouncedsearch.domain.repo.SearchRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindSearchRepoImpl(impl: SearchRepoImpl): SearchRepo
}