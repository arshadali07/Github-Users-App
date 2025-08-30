package com.githubusers.data.data_source.remote

import com.githubusers.data.model.response.GithubUserDto
import retrofit2.Response
import retrofit2.http.GET

interface GithubApiService {

    @GET(GithubApiRoutes.GET_USERS)
    suspend fun getGithubUsers(): Response<List<GithubUserDto>>
}