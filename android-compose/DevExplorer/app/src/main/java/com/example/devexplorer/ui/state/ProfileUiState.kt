package com.example.devexplorer.ui.state

import com.example.devexplorer.data.remote.dto.GitHubEventDto
import com.example.devexplorer.data.remote.dto.GitHubProfileDto
import com.example.devexplorer.data.remote.dto.GitHubRepoDto

data class ProfileUiState(
    val isLoading: Boolean = false,
    val isProfileLoading: Boolean = false,
    val profile: GitHubProfileDto? = null,
    val profileError: String? = null,

    val isRepoLoading: Boolean = false,
    val repos: List<GitHubRepoDto> = emptyList(),
    val profileActivity: List<GitHubEventDto> = emptyList(),
    val error: String? = null,
    val repoError: String? = null
)
