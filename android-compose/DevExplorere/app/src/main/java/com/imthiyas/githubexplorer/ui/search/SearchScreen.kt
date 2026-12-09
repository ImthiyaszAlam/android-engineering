package com.imthiyas.githubexplorer.ui.search

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GithubScreen(
    vm: SearchViewModel = hiltViewModel()
) {

    val uiState by vm.uiState.collectAsStateWithLifecycle()
    val repositories = uiState.repositories
    var query by rememberSaveable {
        mutableStateOf("")
    }


    Scaffold(topBar = { TopAppBar(title = { Text(text = "Search") }) }) { paddingValues ->
        Column(modifier = Modifier
            .padding(paddingValues)
            .padding(horizontal = 16.dp)) {

            OutlinedTextField(
                value = query,
                onValueChange = { newQuery: String ->
                    query = newQuery
                    vm.searchRepo(query = newQuery)
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Search Repo")
                },
                placeholder = {
                    Text("Enter Repo Name...")
                },
                singleLine = true
            )

            LazyColumn() {
                items(repositories) { repo ->
                    Text(
                        text = repo.name,
                    )
                }
            }
        }
    }
}