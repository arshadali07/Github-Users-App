package com.githubusers.presentation.app

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.githubusers.presentation.search_user.SearchUserScreen
import com.githubusers.presentation.user.UserDetailScreen
import com.githubusers.presentation.user_repos.UserRepositoriesScreen
import com.githubusers.presentation.users.UsersScreen

@Composable
fun GithubUsersComposeApp(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            modifier = Modifier.padding(paddingValues = innerPadding),
            navController = navController,
            startDestination = UsersScreenRoute
        ) {
            composable<UsersScreenRoute> {
                UsersScreen(
                    onContainerClick = { user ->
                        val route = UserDetailScreenRoute(userName = user.login)
                        navController.navigate(route = route)
                    },
                    onSearchClick = { navController.navigate(route = SearchUserScreenRoute) }
                )
            }
            composable<UserDetailScreenRoute> {
                UserDetailScreen(
                    onBackClick = navController::navigateUp,
                    onCheckRepoClick = { user ->
                        val route = UserRepositoriesRoute(userName = user.login)
                        navController.navigate(route = route)
                    }
                )
            }
            composable<UserRepositoriesRoute> {
                UserRepositoriesScreen(
                    onBackClick = navController::navigateUp
                )
            }
            composable<SearchUserScreenRoute> {
                SearchUserScreen(
                    onBackClick = navController::navigateUp,
                    onContainerClick = { user ->
                        val route = UserDetailScreenRoute(userName = user.login)
                        navController.navigate(route = route)
                    }
                )
            }
        }
    }
}