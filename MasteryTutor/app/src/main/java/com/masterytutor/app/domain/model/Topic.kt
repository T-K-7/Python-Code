package com.masterytutor.app.domain.model

data class Topic(
    val id: String,
    val name: String,
    val subtopics: List<String>,
    val expertiseGoal: String,
    val knowledgeLevel: KnowledgeLevel,
    val progressPercent: Int,
    val lastSessionDate: Long,
    val systemPrompt: String,
    val createdAt: Long
)

enum class KnowledgeLevel(val displayName: String) {
    COMPLETE_BEGINNER("Complete Beginner"),
    SOME_KNOWLEDGE("Some Knowledge"),
    INTERMEDIATE("Intermediate");

    companion object {
        fun fromDisplayName(name: String): KnowledgeLevel =
            entries.firstOrNull { it.displayName == name } ?: SOME_KNOWLEDGE

        fun fromStoredName(name: String): KnowledgeLevel =
            entries.firstOrNull { it.name == name } ?: SOME_KNOWLEDGE
    }
}
