package com.masterytutor.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MessageResponse(
    val id: String,
    val type: String,
    val role: String,
    val content: List<ContentBlock>,
    val model: String,
    @SerializedName("stop_reason") val stopReason: String?
)

data class ContentBlock(
    val type: String,
    val text: String
)
