package com.example.devexplorer.data.repository

import com.example.devexplorer.data.remote.GithubApiService
import com.example.devexplorer.data.remote.dto.GitHubEventDto
import javax.inject.Inject

class ProfileRepository @Inject constructor(private val githubApiService: GithubApiService) {


    suspend fun getProfileActivity(userName: String): List<GitHubEventDto> {
        return githubApiService.getProfileActivity(userName)
    }
}