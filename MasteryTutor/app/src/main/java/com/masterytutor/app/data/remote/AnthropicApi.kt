package com.masterytutor.app.data.remote

import com.masterytutor.app.data.remote.dto.MessageRequest
import com.masterytutor.app.data.remote.dto.MessageResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AnthropicApi {
    @POST("v1/messages")
    suspend fun sendMessage(@Body request: MessageRequest): MessageResponse
}
