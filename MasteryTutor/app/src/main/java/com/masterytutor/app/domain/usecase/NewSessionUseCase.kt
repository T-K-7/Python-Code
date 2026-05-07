package com.masterytutor.app.domain.usecase

import com.masterytutor.app.data.repository.MessageRepository
import javax.inject.Inject

class NewSessionUseCase @Inject constructor(
    private val messageRepository: MessageRepository
) {
    suspend operator fun invoke(topicId: String) =
        messageRepository.deleteAllForTopic(topicId)
}
