package com.githubusers.presentation.search_user

sealed interface SearchUserScreenEvent {
    data class OnSearchUserNameChangeEvent(val userName: String) : SearchUserScreenEvent
    data object OnSearchUserClickEvent : SearchUserScreenEvent
}