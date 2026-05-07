package com.masterytutor.app.domain.usecase

import com.masterytutor.app.data.repository.TopicRepository
import com.masterytutor.app.domain.model.KnowledgeLevel
import com.masterytutor.app.domain.model.Topic
import java.util.UUID
import javax.inject.Inject

class AddTopicUseCase @Inject constructor(
    private val topicRepository: TopicRepository,
    private val buildSystemPrompt: BuildSystemPromptUseCase
) {
    suspend operator fun invoke(
        name: String,
        subtopics: List<String>,
        expertiseGoal: String,
        knowledgeLevel: KnowledgeLevel
    ) {
        val systemPrompt = buildSystemPrompt(name, expertiseGoal, knowledgeLevel, subtopics)
        val topic = Topic(
            id = UUID.randomUUID().toString(),
            name = name.trim(),
            subtopics = subtopics.map { it.trim() }.filter { it.isNotEmpty() },
            expertiseGoal = expertiseGoal.trim(),
            knowledgeLevel = knowledgeLevel,
            progressPercent = 0,
            lastSessionDate = 0L,
            systemPrompt = systemPrompt,
            createdAt = System.currentTimeMillis()
        )
        topicRepository.insert(topic)
    }
}
