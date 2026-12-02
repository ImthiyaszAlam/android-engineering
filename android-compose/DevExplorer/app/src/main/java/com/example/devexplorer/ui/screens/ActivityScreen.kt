package com.example.devexplorer.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.devexplorer.util.ProfileTab

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.devexplorer.data.remote.dto.GitHubEventDto

@Composable
fun ActivityScreen(activities: List<GitHubEventDto>) {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(activities) { event ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = event.type)
                    Text(text = event.repo.name)
                    Text(text = event.createdAt)
                }
            }
        }
    }
}