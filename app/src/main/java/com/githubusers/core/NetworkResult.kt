package com.githubusers.core

//sealed class NetworkResult<T> {
//    data class Success<T>(val data: T?) : NetworkResult<T>()
//    data class Error(val error: NetworkError) : NetworkResult<Nothing>()
//    data object Loading : NetworkResult<Nothing>()
//}

sealed class NetworkResult<out T> {
    data class Success<out T>(val data: T) : NetworkResult<T>()
    data class Error(val error: NetworkError) : NetworkResult<Nothing>()
    data object Loading : NetworkResult<Nothing>()
    data object Empty : NetworkResult<Nothing>()
}