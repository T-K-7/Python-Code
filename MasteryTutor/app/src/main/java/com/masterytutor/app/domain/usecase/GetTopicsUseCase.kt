package com.masterytutor.app.domain.usecase

import com.masterytutor.app.data.repository.TopicRepository
import com.masterytutor.app.domain.model.Topic
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTopicsUseCase @Inject constructor(
    private val topicRepository: TopicRepository
) {
    operator fun invoke(): Flow<List<Topic>> = topicRepository.getAllTopics()
}
