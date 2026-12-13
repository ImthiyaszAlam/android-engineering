package com.imthiyas.notesapp.data.local



import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    // Read all notes
    @Query("SELECT * FROM notes ORDER BY updatedAt DESC")
    fun getAllNotes(): Flow<List<NoteEntity>>

    // Read a single note
    @Query("SELECT * FROM notes WHERE id = :noteId")
    suspend fun getNoteById(noteId: Int): NoteEntity?

    // Create a note
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertNote(note: NoteEntity)

    // Update a note
    @Update
    suspend fun updateNote(note: NoteEntity)

    // Delete a note
    @Delete
    suspend fun deleteNote(note: NoteEntity)

    // Search notes by title or content
    @Query("""
        SELECT * FROM notes
        WHERE title LIKE '%' || :query || '%'
        OR content LIKE '%' || :query || '%'
        ORDER BY updatedAt DESC
    """)
    fun searchNotes(query: String): Flow<List<NoteEntity>>

    // Filter notes by category
    @Query("""
        SELECT * FROM notes
        WHERE category = :category
        ORDER BY updatedAt DESC
    """)
    fun getNotesByCategory(category: String): Flow<List<NoteEntity>>
}
