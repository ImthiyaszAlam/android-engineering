package com.imthiyas.githubexplorer.data


data class SearchResponse(
    val total_count: Int,
    val incomplete_results: Boolean,
    val items: List<RepoDto>
)

data class RepoDto(
    val id: Int,
    val name: String,
    val full_name: String,
    val description: String?,
    val html_url: String,
    val language: String?,
    val stargazers_count: Int,
    val forks_count: Int,
    val open_issues_count: Int,
    val watchers_count: Int,
    val default_branch: String,
    val created_at: String,
    val updated_at: String,
    val owner: OwnerDto
)

data class OwnerDto(
    val login: String,
    val id: Int,
    val avatar_url: String,
    val html_url: String
)