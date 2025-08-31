package com.githubusers.data.paging_source

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.githubusers.core.GithubApiException
import com.githubusers.data.data_source.remote.GithubApiService
import com.githubusers.data.model.response.GithubUserDto
import com.google.gson.Gson
import java.net.UnknownHostException

const val PAGE_SIZE = 30
const val PAGE_NUMBER = 0

class GithubUsersPagingSource(
    private val service: GithubApiService,
    private val since: Long? = null
) : PagingSource<Int, GithubUserDto>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, GithubUserDto> {

        val page = params.key ?: PAGE_NUMBER
        return try {
            val response = service.getGithubUsers(
                page = page.toString(),
                perPage = PAGE_SIZE.toString(),
                since = since?.toString()
            )
            val data = response.body()

            if (response.isSuccessful) {
                LoadResult.Page(
                    data = data.orEmpty(),
                    prevKey = if (page == 0) null else page - 1,
                    nextKey = if (data.isNullOrEmpty()) null else page + 1
                )
            } else {
                val gson = Gson()
                val errorBody = response.errorBody()?.string()
                val errorResponse = gson.fromJson(errorBody, GithubApiException::class.java)
                LoadResult.Error(Exception(errorResponse.message))
            }
        } catch (t: Throwable) {
            val exception = if (t is UnknownHostException) UnknownHostException("No internet connection")
            else t
            LoadResult.Error(exception)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, GithubUserDto>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}