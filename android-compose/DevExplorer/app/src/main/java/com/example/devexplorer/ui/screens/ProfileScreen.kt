package com.example.devexplorer.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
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

                ProfileTab.OVERVIEW -> if (state.isProfileLoading) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                } else if (state.profileError != null) {
                    Text(text = state.profileError!!)
                } else {
                    OverViewScreen(profile)
                }

                ProfileTab.REPOSITORIES -> if (state.isProfileLoading) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                } else if (state.profileError != null) {
                    Text(text = state.profileError!!)
                } else {
                    RepositoryScreen(repos)
                }

                ProfileTab.ACTIVITY -> ActivityScreen(state.profileActivity)
            }

        }

    }
}