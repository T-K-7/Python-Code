package com.masterytutor.app.domain.usecase

import com.masterytutor.app.data.repository.MessageRepository
import com.masterytutor.app.domain.model.Message
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMessagesUseCase @Inject constructor(
    private val messageRepository: MessageRepository
) {
    operator fun invoke(topicId: String): Flow<List<Message>> =
        messageRepository.getForTopic(topicId)
}
