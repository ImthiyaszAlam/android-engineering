package com.example.devexplorer.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.devexplorer.util.ProfileTab


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.devexplorer.data.remote.dto.GitHubRepoDto

@Composable
fun RepositoryScreen(repos: List<GitHubRepoDto>) {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(repos) { repo ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = repo.name)
                    Text(text = repo.description ?: "No description")
                    Text(text = "Language: ${repo.language ?: "Unknown"}")
                }
            }
        }
    }
}