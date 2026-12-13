package com.imthiyas.notesapp.domain.repository



import com.imthiyas.notesapp.data.local.NoteEntity
import kotlinx.coroutines.flow.Flow

interface NotesRepository {

    fun getAllNotes(): Flow<List<NoteEntity>>

    suspend fun getNoteById(id: Int): NoteEntity?

    suspend fun insertNote(note: NoteEntity)

    suspend fun updateNote(note: NoteEntity)

    suspend fun deleteNote(note: NoteEntity)

    fun searchNotes(query: String): Flow<List<NoteEntity>>

    fun getNotesByCategory(category: String): Flow<List<NoteEntity>>
}
