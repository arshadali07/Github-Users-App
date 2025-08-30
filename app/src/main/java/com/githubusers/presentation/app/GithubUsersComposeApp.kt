package com.githubusers.presentation.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.githubusers.presentation.users.UsersScreen

@Composable
fun GithubUsersComposeApp(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = UsersScreen
    ) {
        composable<UsersScreen> {
            UsersScreen()
        }
    }
}