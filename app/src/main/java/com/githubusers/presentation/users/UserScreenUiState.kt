package com.githubusers.presentation.users

data class UserScreenUiState(
    val searchInputValue: String = "",
    val selectedFilter: FilterType = FilterType.NONE
)

enum class FilterType(val innerValue: String) {
    NONE(innerValue = "No filter"), SINCE(innerValue = "since")
}