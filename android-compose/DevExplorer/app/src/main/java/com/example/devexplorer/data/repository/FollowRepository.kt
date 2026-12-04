package com.example.devexplorer.data.repository

import com.example.devexplorer.data.remote.GithubApiService
import com.example.devexplorer.data.remote.dto.GitHubUserDto
import javax.inject.Inject

interface FollowRepository {


    suspend fun getFollowers(userName: String): List<GitHubUserDto>
    suspend fun getFollowing(userName: String): List<GitHubUserDto>
}