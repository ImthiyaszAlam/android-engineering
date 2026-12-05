package com.example.devexplorer.data.remote.api

import com.example.devexplorer.data.remote.dto.GitHubUserDto
import retrofit2.http.GET
import retrofit2.http.Path

interface FollowApiService {

    @GET("users/{username}/followers")
    suspend fun getFollowers(
        @Path("username") userName: String
    ): List<GitHubUserDto>

    @GET("users/{username}/following")
    suspend fun getFollowing(
        @Path("username") userName: String
    ): List<GitHubUserDto>
}