package com.githubusers.presentation.users

sealed interface UserScreenEvent {
    data class OnSearchInputChangeEvent(val searchInput: String) : UserScreenEvent
    data class OnFilterChangeEvent(val filterType: FilterType) : UserScreenEvent
}