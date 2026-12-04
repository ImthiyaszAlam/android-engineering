package com.example.devexplorer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.devexplorer.data.repository.FollowRepository
import com.example.devexplorer.domain.FollowRepoImpl
import com.example.devexplorer.ui.state.FollowUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class FollowViewModel @Inject constructor(private val followRepository: FollowRepository) :
    ViewModel() {

    private val _uiState = MutableStateFlow(FollowUiState())
    val uiState: StateFlow<FollowUiState> = _uiState.asStateFlow()

    init {
        loadFollow("123")
    }

    fun loadFollow(userName: String) {


        viewModelScope.launch {

            try {

                val defFollowers = async {
                    followRepository.getFollowers(userName)
                }
                val defFollowing = async {
                    followRepository.getFollowing(userName)
                }

                val followers = defFollowers.await()
                val following = defFollowing.await()

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        followers = followers,
                        following = following
                    )
                }


            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, error = e.message ?: "Something went wrong !")
                }
            }
        }

    }

}