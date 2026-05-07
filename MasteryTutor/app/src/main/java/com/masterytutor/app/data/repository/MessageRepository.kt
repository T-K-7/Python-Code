package com.masterytutor.app.data.repository

import com.masterytutor.app.data.local.db.MessageDao
import com.masterytutor.app.data.local.db.entity.MessageEntity
import com.masterytutor.app.domain.model.Message
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MessageRepository @Inject constructor(
    private val messageDao: MessageDao
) {
    fun getForTopic(topicId: String): Flow<List<Message>> =
        messageDao.getMessagesForTopic(topicId).map { entities -> entities.map { it.toDomain() } }

    suspend fun getForTopicOnce(topicId: String): List<Message> =
        messageDao.getMessagesForTopicOnce(topicId).map { it.toDomain() }

    suspend fun insert(message: Message) =
        messageDao.insertMessage(message.toEntity())

    suspend fun deleteAllForTopic(topicId: String) =
        messageDao.deleteMessagesForTopic(topicId)

    private fun MessageEntity.toDomain() = Message(
        id = id,
        topicId = topicId,
        role = role,
        content = content,
        timestamp = timestamp
    )

    private fun Message.toEntity() = MessageEntity(
        id = id,
        topicId = topicId,
        role = role,
        content = content,
        timestamp = timestamp
    )
}
