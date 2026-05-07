package com.masterytutor.app.data.remote

import okhttp3.Interceptor
import okhttp3.Response

class ApiKeyInterceptor(
    private val getApiKey: () -> String
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val request = original.newBuilder()
            .header("x-api-key", getApiKey())
            .header("anthropic-version", "2023-06-01")
            .header("Content-Type", "application/json")
            .build()
        return chain.proceed(request)
    }
}
