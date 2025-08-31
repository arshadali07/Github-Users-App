package com.githubusers.core

import com.google.gson.annotations.SerializedName

data class GithubApiException(
    @SerializedName("message")
    val message: String?,
    @SerializedName("status")
    val status: String?
)
