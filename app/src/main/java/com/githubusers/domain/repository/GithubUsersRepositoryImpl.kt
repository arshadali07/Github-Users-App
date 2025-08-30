package com.githubusers.domain.repository

import com.githubusers.core.BaseRepository
import com.githubusers.core.NetworkResult
import com.githubusers.data.data_source.remote.GithubApiService
import com.githubusers.data.model.response.GithubUserDetailDto
import com.githubusers.data.model.response.GithubUserDto
import com.githubusers.data.model.response.GithubUserRepositoryDto
import com.githubusers.data.repository.GithubUsersRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GithubUsersRepositoryImpl @Inject constructor(
    private val service: GithubApiService
) : GithubUsersRepository, BaseRepository {

    override fun getGithubUsers(): Flow<NetworkResult<List<GithubUserDto>>>
    = safeApiCall(apiResponse = { service.getGithubUsers() })

    override fun getGithubUserDetails(userName: String?): Flow<NetworkResult<GithubUserDetailDto>>
    = safeApiCall(apiResponse = { service.getGithubUserDetails(userName) })

    override fun getGithubUserRepositories(userName: String?): Flow<NetworkResult<List<GithubUserRepositoryDto>>>
    = safeApiCall(apiResponse = { service.getGithubUserRepositories(userName) })
}