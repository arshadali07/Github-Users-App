package com.githubusers.core

import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response

class HeaderInterceptor() : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest: Request = chain.request()

        val newRequest = originalRequest.newBuilder().apply {
            addHeader(name = "Accept", value = "application/vnd.github+json")
            addHeader(name = "X-GitHub-Api-Version", value = "2022-11-28")
        }.build()

        return chain.proceed(newRequest)
    }
}