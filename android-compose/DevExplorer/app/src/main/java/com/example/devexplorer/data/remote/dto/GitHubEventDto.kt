package com.example.devexplorer.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GitHubEventDto(
    val id: String,
    val type: String,
    val actor: GitHubEventActorDto,
    val repo: GitHubEventRepoDto,
    val payload: GitHubEventPayloadDto? = null,
    val public: Boolean,
    @SerialName("created_at")
    val createdAt: String
)

@Serializable
data class GitHubEventActorDto(
    val id: Int,
    val login: String,
    @SerialName("avatar_url")
    val avatarUrl: String
)

@Serializable
data class GitHubEventRepoDto(
    val id: Long,
    val name: String,
    val url: String
)

@Serializable
data class GitHubEventPayloadDto(
    val action: String? = null,
    val ref: String? = null,
    @SerialName("ref_type")
    val refType: String? = null
)
