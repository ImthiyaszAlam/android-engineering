package com.imthiyas.notesapp.presentation.notes


import com.imthiyas.notesapp.data.local.NoteEntity

data class NotesUiState(
    val notes: List<NoteEntity> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: String = "All",
    val isLoading: Boolean = true,
    val error: String? = null
)
