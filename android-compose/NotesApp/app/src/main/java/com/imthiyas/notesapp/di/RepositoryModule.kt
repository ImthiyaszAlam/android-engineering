package com.imthiyas.notesapp.di


import com.imthiyas.notesapp.data.repository.NotesRepositoryImpl
import com.imthiyas.notesapp.domain.repository.NotesRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindNotesRepository(
        implementation: NotesRepositoryImpl
    ): NotesRepository
}
