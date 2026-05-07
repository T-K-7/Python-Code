package com.masterytutor.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MessageRequest(
    val model: String = "claude-sonnet-4-20250514",
    @SerializedName("max_tokens") val maxTokens: Int = 2048,
    val system: String,
    val messages: List<ApiMessage>
)

data class ApiMessage(
    val role: String,
    val content: String
)
