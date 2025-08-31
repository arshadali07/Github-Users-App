package com.githubusers.presentation.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.githubusers.data.repository.GithubUsersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class UsersViewModel @Inject constructor(
    private val repository: GithubUsersRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(UserScreenUiState())
    val uiState = _uiState.asStateFlow()
    val usersFlow = repository.getGithubUsers(
        since = {
            val input = _uiState.value.searchInputValue
            if (input.isNotBlank() && _uiState.value.selectedFilter == FilterType.SINCE) {
                input.toLongOrNull()
            } else null
        }
    ).cachedIn(scope = viewModelScope)

    fun onEvent(event: UserScreenEvent) {
        when (event) {
            is UserScreenEvent.OnSearchInputChangeEvent -> onSearchInputChange(event.searchInput)
            is UserScreenEvent.OnFilterChangeEvent -> onFilterChange(event.filterType)
        }
    }

    fun removeFilter(onComplete: () -> Unit) {
        _uiState.update { it.copy(searchInputValue = "") }
        onComplete()
    }

    private fun onSearchInputChange(searchInput: String) {
        _uiState.update { it.copy(searchInputValue = searchInput) }
    }

    private fun onFilterChange(filterType: FilterType) {
        _uiState.update { it.copy(selectedFilter = filterType) }

    }
}