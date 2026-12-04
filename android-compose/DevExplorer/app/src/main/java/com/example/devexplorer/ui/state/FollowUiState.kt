package com.example.devexplorer.ui.state

import com.example.devexplorer.data.remote.dto.GitHubUserDto

data class FollowUiState(
    val isLoading: Boolean = false,
    val followers: List<GitHubUserDto> = emptyList(),
    val following: List<GitHubUserDto> = emptyList(),
    val error: String? = null
)