package com.githubusers.presentation.app

import kotlinx.serialization.Serializable

@Serializable data object UsersScreenRoute
@Serializable data class UserDetailScreenRoute(val userName: String?)