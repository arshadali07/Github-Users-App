package com.githubusers.presentation.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay

@Composable
fun GithubUsersComposeApp(
    modifier: Modifier = Modifier
) {
    val backStack = rememberNavBackStack(UsersScreen)
    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                is UsersScreen -> {
                    NavEntry(key = key) {

                    }
                }
                is SearchUsersScreen -> {
                    NavEntry(key = key) {

                    }
                }
                else -> error("Unknown route: $key")
            }
        }
    )
}