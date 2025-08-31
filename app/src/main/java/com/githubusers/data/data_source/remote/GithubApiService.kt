package com.githubusers.data.data_source.remote

import com.githubusers.data.model.response.GithubUserDetailDto
import com.githubusers.data.model.response.GithubUserDto
import com.githubusers.data.model.response.GithubUserRepositoryDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GithubApiService {

    @GET(GithubApiRoutes.GET_USERS)
    suspend fun getGithubUsers(
        @Query("page") page: String?,
        @Query("per_page") perPage: String?,
        @Query("since") since: String?
    ): Response<List<GithubUserDto>>

    @GET(GithubApiRoutes.GET_USER_DETAILS)
    suspend fun getGithubUserDetails(
        @Path("userName") userName: String?
    ): Response<GithubUserDetailDto>

    @GET(GithubApiRoutes.GET_USER_REPOSITORIES)
    suspend fun getGithubUserRepositories(
        @Path("userName") userName: String?
    ): Response<List<GithubUserRepositoryDto>>
}