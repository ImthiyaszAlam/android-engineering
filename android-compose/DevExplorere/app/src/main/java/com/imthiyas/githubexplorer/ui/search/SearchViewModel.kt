package com.imthiyas.githubexplorer.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imthiyas.githubexplorer.data.repository.GithubRepository
import com.imthiyas.githubexplorer.ui.state.GithubUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(private val githubRepository: GithubRepository) :
    ViewModel() {

    private val _uiState = MutableStateFlow(GithubUiState())
    val uiState: StateFlow<GithubUiState> = _uiState.asStateFlow()


    fun searchRepo(query: String) {
        if (query.isBlank()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            try {

                val searchResponse = githubRepository.search(query)
                _uiState.update {
                    it.copy(isLoading = true, error = null, repositories = searchResponse.items)
                }

            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, error = e.message ?: "Something went wrong!")
                }
            }
        }

    }

}