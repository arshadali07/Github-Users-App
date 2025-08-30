package com.githubusers.core

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import retrofit2.Response
import java.net.UnknownHostException

interface BaseRepository {
    fun <T> safeApiCall(apiResponse: suspend () -> Response<T>): Flow<NetworkResult<T>> {
        return flow {
            emit(NetworkResult.Loading)
            val response = apiResponse()
            if (response.isSuccessful) {
                response.body()?.let { data ->
                    emit(NetworkResult.Success(data))
                } ?: emit(NetworkResult.Empty)
            }else {
                val error = getNetworkError(response.code())
                emit(NetworkResult.Error(error))
            }
        }.catch { e ->
            val message = if (e is UnknownHostException) NetworkErrorType.NO_INTERNET.message
            else e.message ?: "Something went wrong"
            val error = NetworkError(
                statusCode = -1,
                errorMessage = message
            )
            emit(NetworkResult.Error(error))
        }
    }

    private fun getNetworkError(statusCode: Int): NetworkError {
        val message = when(statusCode) {
            400 -> NetworkErrorType.BAD_REQUEST.message
            401 -> NetworkErrorType.UNAUTHORIZED.message
            403 -> NetworkErrorType.FORBIDDEN.message
            404 -> NetworkErrorType.NOT_FOUND.message
            408 -> NetworkErrorType.REQUEST_TIMEOUT.message
            429 -> NetworkErrorType.TOO_MANY_REQUESTS.message
            in 500..600  -> NetworkErrorType.INTERNAL_SERVER_ERROR.message
            else -> NetworkErrorType.UNKNOWN.message
        }
        return NetworkError(
            statusCode = statusCode,
            errorMessage = message
        )
    }
}