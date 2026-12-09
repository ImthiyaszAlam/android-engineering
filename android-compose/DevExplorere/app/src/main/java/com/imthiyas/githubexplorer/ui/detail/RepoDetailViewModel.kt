package com.imthiyas.githubexplorer.ui.detail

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
class RepoDetailViewModel @Inject constructor(private val githubRepository: GithubRepository) :
    ViewModel() {


    private val _uiState = MutableStateFlow(GithubUiState())
    val uiState: StateFlow<GithubUiState> = _uiState.asStateFlow()


    fun repoDetails(owner: String, repo: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            try {
                val repoDetail = githubRepository.getRepo(owner = owner, repo = repo)
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = null,
                        selectedRepository = repoDetail
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, error = e.message ?: "Something went wrong !")
                }
            }

        }
    }

}