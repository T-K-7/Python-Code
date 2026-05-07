package com.masterytutor.app.domain.usecase

import com.masterytutor.app.data.repository.ChatRepository
import com.masterytutor.app.data.repository.MessageRepository
import com.masterytutor.app.data.repository.TopicRepository
import com.masterytutor.app.domain.model.Message
import java.util.UUID
import javax.inject.Inject

class SendMessageUseCase @Inject constructor(
    private val chatRepository: ChatRepository,
    private val messageRepository: MessageRepository,
    private val topicRepository: TopicRepository
) {
    suspend operator fun invoke(topicId: String, userContent: String): Result<Message> {
        val userMsg = Message(
            id = UUID.randomUUID().toString(),
            topicId = topicId,
            role = "user",
            content = userContent,
            timestamp = System.currentTimeMillis()
        )
        messageRepository.insert(userMsg)

        val topic = topicRepository.getById(topicId)
            ?: return Result.failure(Exception("Topic not found"))

        val history = messageRepository.getForTopicOnce(topicId)

        return chatRepository.sendMessage(topic.systemPrompt, history).map { responseText ->
            val assistantMsg = Message(
                id = UUID.randomUUID().toString(),
                topicId = topicId,
                role = "assistant",
                content = responseText,
                timestamp = System.currentTimeMillis()
            )
            messageRepository.insert(assistantMsg)
            topicRepository.updateLastSession(topicId, System.currentTimeMillis())
            assistantMsg
        }
    }
}
