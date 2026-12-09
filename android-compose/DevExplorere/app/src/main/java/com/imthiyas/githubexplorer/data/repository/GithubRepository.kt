package com.imthiyas.githubexplorer.data.repository

import android.R
import com.imthiyas.githubexplorer.data.RepoDto
import com.imthiyas.githubexplorer.data.SearchResponse

interface GithubRepository {

    suspend fun search(
        query: String,
        perPage: Int
    ): SearchResponse


    suspend fun getRepo(
        owner: String,
        repo: String
    ): RepoDto

}