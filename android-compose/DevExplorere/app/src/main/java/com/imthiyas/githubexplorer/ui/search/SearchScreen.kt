package com.imthiyas.githubexplorer.ui.search

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    vm: SearchViewModel = hiltViewModel()
) {

    val uiState by vm.uiState.collectAsStateWithLifecycle()
    val repositories = uiState.repositories

    Scaffold(topBar = { TopAppBar(title = { Text(text = "Search") }) }) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            LazyColumn() {
                items(uiState.repositories) { repo ->
                    Text(
                        text = repo.name,
                    )
                }
            }
        }
    }
}