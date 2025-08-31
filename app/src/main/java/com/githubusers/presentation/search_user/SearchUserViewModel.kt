package com.githubusers.presentation.search_user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.githubusers.core.NetworkResult
import com.githubusers.data.model.response.GithubUserDetailDto
import com.githubusers.data.repository.GithubUsersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchUserViewModel @Inject constructor(
    private val repository: GithubUsersRepository
): ViewModel() {

    private val _uiState = MutableStateFlow(SearchUserUiState())
    val uiState = _uiState.asStateFlow()

    fun onEvent(event: SearchUserScreenEvent) {
        when (event) {
            is SearchUserScreenEvent.OnSearchUserNameChangeEvent -> onSearchUserNameChange(event.userName)
            is SearchUserScreenEvent.OnSearchUserClickEvent -> onSearchUserClick()
        }
    }

    private fun onSearchUserNameChange(userName: String) {
        _uiState.update { it.copy(searchUserName = userName, errorMessage = null) }
        if (userName.isBlank()) {
            _uiState.update { it.copy(userDto = null) }
        }
    }

    private fun onSearchUserClick() = getUser()

    private fun getUser() {
        val userName = uiState.value.searchUserName
        viewModelScope.launch {
            repository.getGithubUserDetails(userName = userName).collectLatest { result ->
                _uiState.update { it.copy(isApiLoading = result is NetworkResult.Loading) }
                when (result) {
                    is NetworkResult.Empty -> {}
                    is NetworkResult.Error -> _uiState.update { it.copy(errorMessage = result.error.errorMessage) }
                    is NetworkResult.Loading -> {}
                    is NetworkResult.Success -> setUserDetailSuccess(result.data)
                }
            }
        }
    }

    private fun setUserDetailSuccess(data: GithubUserDetailDto) {
        _uiState.update { it.copy(userDto = data) }
    }
}