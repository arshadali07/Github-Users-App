package com.githubusers.data.repository

import com.githubusers.core.NetworkResult
import com.githubusers.data.model.response.GithubUserDto
import kotlinx.coroutines.flow.Flow

interface GithubUsersRepository {
    fun getGithubUsers(): Flow<NetworkResult<List<GithubUserDto>>>
}