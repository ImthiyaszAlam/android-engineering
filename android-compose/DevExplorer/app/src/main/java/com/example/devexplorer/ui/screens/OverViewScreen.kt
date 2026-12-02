package com.example.devexplorer.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import coil3.compose.AsyncImage
import com.example.devexplorer.data.remote.dto.GitHubProfileDto
import com.example.devexplorer.util.ProfileTab

@Composable
fun OverViewScreen(profile: GitHubProfileDto?) {
    if (profile == null) {
        Text(text = "Profile Info not available")
        return
    }


    Column() {

        AsyncImage(model = profile.avatarUrl, contentDescription = null)
        HorizontalDivider()
        Text(text = profile.name ?: profile.login)
        Text(text = profile.bio ?: "No bio available")
    }
}