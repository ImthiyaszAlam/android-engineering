package com.imthiyas.githubexplorer.data

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GithubApi {

    @GET("search/repositories")
    suspend fun searchRepo(
        @Query("q") query: String,
        @Query("per_page") perPage: Int = 30
    ): SearchResponse


    @GET("repos/{owner}/repo")
    suspend fun getRepo(
        @Path("owner") owner: String,
        @Path("repo") repo: String
    ): RepoDto
}