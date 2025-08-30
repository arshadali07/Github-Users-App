package com.githubusers.data.repository

import com.githubusers.core.NetworkResult
import com.githubusers.data.model.response.GithubUserDetailDto
import com.githubusers.data.model.response.GithubUserDto
import com.githubusers.data.model.response.GithubUserRepositoryDto
import kotlinx.coroutines.flow.Flow

interface GithubUsersRepository {
    fun getGithubUsers(): Flow<NetworkResult<List<GithubUserDto>>>
    fun getGithubUserDetails(userName: String?): Flow<NetworkResult<GithubUserDetailDto>>
    fun getGithubUserRepositories(userName: String?): Flow<NetworkResult<List<GithubUserRepositoryDto>>>
}