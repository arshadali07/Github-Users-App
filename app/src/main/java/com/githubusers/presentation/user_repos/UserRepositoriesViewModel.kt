package com.githubusers.presentation.user_repos

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.githubusers.core.NetworkResult
import com.githubusers.data.repository.GithubUsersRepository
import com.githubusers.presentation.app.UserRepositoriesRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class UserRepositoriesViewModel @Inject constructor(
    private val repository: GithubUsersRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val route = savedStateHandle.toRoute<UserRepositoriesRoute>()

    val userRepositoriesFlow = repository.getGithubUserRepositories(userName = route.userName).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = NetworkResult.Loading
    )
}