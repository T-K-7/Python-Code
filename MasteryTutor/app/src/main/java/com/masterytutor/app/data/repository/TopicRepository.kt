package com.masterytutor.app.data.repository

import com.masterytutor.app.data.local.db.TopicDao
import com.masterytutor.app.data.local.db.entity.TopicEntity
import com.masterytutor.app.domain.model.KnowledgeLevel
import com.masterytutor.app.domain.model.Topic
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TopicRepository @Inject constructor(
    private val topicDao: TopicDao
) {
    fun getAllTopics(): Flow<List<Topic>> =
        topicDao.getAllTopics().map { entities -> entities.map { it.toDomain() } }

    suspend fun getById(id: String): Topic? =
        topicDao.getTopicById(id)?.toDomain()

    suspend fun insert(topic: Topic) =
        topicDao.insertTopic(topic.toEntity())

    suspend fun deleteById(id: String) =
        topicDao.deleteTopicById(id)

    suspend fun updateLastSession(id: String, date: Long) =
        topicDao.updateLastSessionDate(id, date)

    suspend fun updateProgress(id: String, progress: Int) =
        topicDao.updateProgress(id, progress)

    private fun TopicEntity.toDomain() = Topic(
        id = id,
        name = name,
        subtopics = subtopics.split(",").map { it.trim() }.filter { it.isNotEmpty() },
        expertiseGoal = expertiseGoal,
        knowledgeLevel = KnowledgeLevel.fromStoredName(knowledgeLevel),
        progressPercent = progressPercent,
        lastSessionDate = lastSessionDate,
        systemPrompt = systemPrompt,
        createdAt = createdAt
    )

    private fun Topic.toEntity() = TopicEntity(
        id = id,
        name = name,
        subtopics = subtopics.joinToString(","),
        expertiseGoal = expertiseGoal,
        knowledgeLevel = knowledgeLevel.name,
        progressPercent = progressPercent,
        lastSessionDate = lastSessionDate,
        systemPrompt = systemPrompt,
        createdAt = createdAt
    )
}
