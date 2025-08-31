package com.githubusers.presentation.search_user

import com.githubusers.data.model.response.GithubUserDetailDto

data class SearchUserUiState(
    val isApiLoading: Boolean = false,
    val searchUserName: String = "",
    val userDto: GithubUserDetailDto? = null,
    val errorMessage: String? = null
)
