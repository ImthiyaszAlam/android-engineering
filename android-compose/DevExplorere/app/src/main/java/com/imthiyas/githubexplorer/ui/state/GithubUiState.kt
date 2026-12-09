package com.imthiyas.githubexplorer.ui.state

import com.imthiyas.githubexplorer.data.RepoDto

data class GithubUiState(
    val isLoading: Boolean = false,
    val repositories: List<RepoDto> = emptyList(),
    val selectedRepository: RepoDto? = null,
    val error: String? = null
)