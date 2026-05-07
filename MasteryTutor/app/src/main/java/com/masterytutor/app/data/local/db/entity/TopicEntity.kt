package com.masterytutor.app.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "topics")
data class TopicEntity(
    @PrimaryKey val id: String,
    val name: String,
    val subtopics: String,
    val expertiseGoal: String,
    val knowledgeLevel: String,
    val progressPercent: Int = 0,
    val lastSessionDate: Long = 0L,
    val systemPrompt: String,
    val createdAt: Long
)
