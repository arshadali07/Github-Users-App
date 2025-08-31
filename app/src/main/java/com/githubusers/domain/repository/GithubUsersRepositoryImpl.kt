package com.githubusers.domain.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.githubusers.core.BaseRepository
import com.githubusers.core.NetworkResult
import com.githubusers.data.data_source.remote.GithubApiService
import com.githubusers.data.model.response.GithubUserDetailDto
import com.githubusers.data.model.response.GithubUserDto
import com.githubusers.data.model.response.GithubUserRepositoryDto
import com.githubusers.data.paging_source.GithubUsersPagingSource
import com.githubusers.data.paging_source.PAGE_NUMBER
import com.githubusers.data.paging_source.PAGE_SIZE
import com.githubusers.data.repository.GithubUsersRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GithubUsersRepositoryImpl @Inject constructor(
    private val service: GithubApiService
) : GithubUsersRepository, BaseRepository {

    override fun getGithubUsers(since: () -> Long?): Flow<PagingData<GithubUserDto>> {
        return Pager(
            config = PagingConfig(pageSize = PAGE_SIZE),
            initialKey = PAGE_NUMBER,
            pagingSourceFactory = {
                GithubUsersPagingSource(
                    service = service,
                    since = since()
                )
            }
        ).flow
    }

    override fun getGithubUserDetails(userName: String?): Flow<NetworkResult<GithubUserDetailDto>>
    = safeApiCall(apiResponse = { service.getGithubUserDetails(userName) })

    override fun getGithubUserRepositories(userName: String?): Flow<NetworkResult<List<GithubUserRepositoryDto>>>
    = safeApiCall(apiResponse = { service.getGithubUserRepositories(userName) })
}