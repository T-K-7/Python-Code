package com.masterytutor.app.domain.usecase

import com.masterytutor.app.data.repository.TopicRepository
import javax.inject.Inject

class DeleteTopicUseCase @Inject constructor(
    private val topicRepository: TopicRepository
) {
    suspend operator fun invoke(topicId: String) = topicRepository.deleteById(topicId)
}
