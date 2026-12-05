package com.example.devexplorer.domain

import com.example.devexplorer.data.remote.GithubApiService
import com.example.devexplorer.data.remote.api.FollowApiService
import com.example.devexplorer.data.remote.dto.GitHubUserDto
import com.example.devexplorer.data.repository.FollowRepository
import javax.inject.Inject

class FollowRepoImpl @Inject constructor(private val apiService: FollowApiService) :
    FollowRepository {
    override suspend fun getFollowers(userName: String): List<GitHubUserDto> {
        return apiService.getFollowers(userName)
    }

    override suspend fun getFollowing(userName: String): List<GitHubUserDto> {
        return apiService.getFollowing(userName)
    }

}