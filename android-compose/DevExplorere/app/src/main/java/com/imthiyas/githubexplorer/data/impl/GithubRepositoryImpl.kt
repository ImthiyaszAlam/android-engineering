package com.imthiyas.githubexplorer.data.impl

import com.imthiyas.githubexplorer.data.GithubApi
import com.imthiyas.githubexplorer.data.RepoDto
import com.imthiyas.githubexplorer.data.SearchResponse
import com.imthiyas.githubexplorer.data.repository.GithubRepository
import javax.inject.Inject

class GithubRepositoryImpl @Inject constructor(private val githubApi: GithubApi) :
    GithubRepository {
    override suspend fun search(query: String, perPage: Int): SearchResponse {
        return githubApi.searchRepo(query, perPage)
    }

    override suspend fun getRepo(
        owner: String,
        repo: String
    ): RepoDto {
        return githubApi.getRepo(owner, repo)
    }
}