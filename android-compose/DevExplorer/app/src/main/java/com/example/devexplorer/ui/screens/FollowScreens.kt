package com.example.devexplorer.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.devexplorer.ui.viewmodel.FollowViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FollowScreens(
    viewModel: FollowViewModel = hiltViewModel()
) {

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val followers = state.followers
    val following = state.followers

    Scaffold(topBar = { TopAppBar(title = { Text(text = "Followe/Followers") }) }) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            Text(text =followers.toString())
            Text(text =following.toString())
        }
    }
}