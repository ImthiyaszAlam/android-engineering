package com.imthiyas.notesapp.presentation.notes



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imthiyas.notesapp.data.local.NoteEntity
import com.imthiyas.notesapp.domain.repository.NotesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val repository: NotesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()

    init {
        observeNotes()
    }

    private fun observeNotes() {
        viewModelScope.launch {
            combine(
                repository.getAllNotes(),
                _uiState.map { it.searchQuery }.distinctUntilChanged(),
                _uiState.map { it.selectedCategory }.distinctUntilChanged()
            ) { notes, query, category ->

                var filteredNotes = notes

                if (category != "All") {
                    filteredNotes = filteredNotes.filter {
                        it.category == category
                    }
                }

                if (query.isNotBlank()) {
                    filteredNotes = filteredNotes.filter {
                        it.title.contains(query, ignoreCase = true) ||
                                it.content.contains(query, ignoreCase = true)
                    }
                }

                _uiState.value.copy(
                    notes = filteredNotes,
                    isLoading = false,
                    error = null
                )

            }.collect { state ->
                _uiState.update { state }
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update {
            it.copy(searchQuery = query)
        }
    }

    fun selectCategory(category: String) {
        _uiState.update {
            it.copy(selectedCategory = category)
        }
    }


    suspend fun saveNote(
        id: Int = 0,
        title: String,
        content: String,
        category: String
    ): Boolean {

        if (title.isBlank()) {
            _uiState.update {
                it.copy(error = "Title cannot be empty")
            }
            return false
        }

        if (content.isBlank()) {
            _uiState.update {
                it.copy(error = "Content cannot be empty")
            }
            return false
        }

        return try {
            if (id == 0) {

                repository.insertNote(
                    NoteEntity(
                        title = title.trim(),
                        content = content.trim(),
                        category = category
                    )
                )

            } else {

                val existingNote = repository.getNoteById(id)
                    ?: return false

                repository.updateNote(
                    existingNote.copy(
                        title = title.trim(),
                        content = content.trim(),
                        category = category,
                        updatedAt = System.currentTimeMillis()
                    )
                )
            }

            _uiState.update { it.copy(error = null) }
            true

        } catch (e: Exception) {
            _uiState.update {
                it.copy(error = "Unable to save note")
            }
            false
        }
    }


    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch {
            try {
                repository.deleteNote(note)
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(error = "Unable to delete note")
                }
            }
        }
    }

    fun clearError() {
        _uiState.update {
            it.copy(error = null)
        }
    }


    suspend fun getNoteById(id: Int): NoteEntity? {
        return repository.getNoteById(id)
    }

}
