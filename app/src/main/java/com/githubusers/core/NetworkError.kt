package com.githubusers.core

data class NetworkError(
    val statusCode: Int,
    val errorMessage: String
)

enum class NetworkErrorType(val message: String) {
    BAD_REQUEST(message = "Invalid request"), //400
    UNAUTHORIZED(message = "The client must authenticate itself to get the requested response."), //401
    FORBIDDEN(message = "The client does not have access rights to the content."), // 403
    NOT_FOUND(message = "The server cannot find the requested resource"), //404
    REQUEST_TIMEOUT(message = "Request took too much time in processing"), //408
    TOO_MANY_REQUESTS("The user has sent too many requests in a given amount of time"), //429
    INTERNAL_SERVER_ERROR("The server has encountered a situation it does not know how to handle"), //500
    NO_INTERNET(message = "Internet is not working"),
    UNKNOWN(message = "Unknow error"),
}