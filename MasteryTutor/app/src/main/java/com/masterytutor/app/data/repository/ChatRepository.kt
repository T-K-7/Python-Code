package com.masterytutor.app.data.repository

import com.masterytutor.app.data.remote.AnthropicApi
import com.masterytutor.app.data.remote.dto.ApiMessage
import com.masterytutor.app.data.remote.dto.MessageRequest
import com.masterytutor.app.domain.model.Message
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor(
    private val api: AnthropicApi
) {
    suspend fun sendMessage(systemPrompt: String, history: List<Message>): Result<String> =
        runCatching {
            val apiMessages = history.map { ApiMessage(role = it.role, content = it.content) }
            val response = api.sendMessage(
                MessageRequest(
                    system = systemPrompt,
                    messages = apiMessages
                )
            )
            response.content.firstOrNull { it.type == "text" }?.text
                ?: error("Empty response from Anthropic API")
        }
}
