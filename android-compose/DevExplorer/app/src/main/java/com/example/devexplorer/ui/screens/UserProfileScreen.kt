package com.example.devexplorer.ui.screens

import android.util.Log
import android.widget.Space
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.devexplorer.data.remote.dto.GitHubEventDto
import com.example.devexplorer.data.remote.dto.GitHubProfileDto
import com.example.devexplorer.data.remote.dto.GitHubRepoDto
import com.example.devexplorer.ui.viewmodel.UserProfileViewModel
import com.example.devexplorer.util.ProfileTab

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserProfileScreen(
    userName: String,
    viewModel: UserProfileViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val profile = state.profile
    val repos = state.repos
    val profileDto = state.profileActivity
    var selectedTab by remember { mutableStateOf(ProfileTab.OVERVIEW) }


    LaunchedEffect(userName) {
        viewModel.loadUserProfile(userName)
    }
    Log.d("PROFILE_DEBUG", "Screen username: $userName")


    Scaffold(
        topBar = { TopAppBar({ Text(text = "Profile") }) }
    ) { padding ->

        Column(modifier = Modifier.padding(padding)) {
            AsyncImage(
                model = profile?.avatarUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
            )
            Text(text = profile?.name ?: "Unknown Name")
            Text(text = profile?.bio ?: "NA")
            Text(text = profile?.followers.toString())
            Text(text = profile?.following.toString())
            Text(text = profile?.publicRepos.toString())

            Spacer(modifier = Modifier.height(16.dp))

            TabRow(selectedTabIndex = selectedTab.ordinal) {
                ProfileTab.entries.forEach { tab ->
                    Tab(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        text = { Text(tab.title) }
                    )
                }
            }


            when (selectedTab) {

                ProfileTab.OVERVIEW -> OverViewScreen(profile)
                ProfileTab.REPOSITORIES -> RepositoryScreen(repos)
                ProfileTab.ACTIVITY -> ActivityScreen(state.profileActivity)
            }

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(repos.size) { index ->
                    val repo = repos[index]

                    Column {
                        Text(text = repo.name)
                        Text(text = repo.description ?: "No description")
                    }
                }
            }
        }
    }
}