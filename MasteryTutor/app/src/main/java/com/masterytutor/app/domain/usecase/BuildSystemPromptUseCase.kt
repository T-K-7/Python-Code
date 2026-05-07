package com.masterytutor.app.domain.usecase

import com.masterytutor.app.domain.model.KnowledgeLevel
import javax.inject.Inject

class BuildSystemPromptUseCase @Inject constructor() {
    operator fun invoke(
        topicName: String,
        expertiseGoal: String,
        knowledgeLevel: KnowledgeLevel,
        subtopics: List<String>
    ): String = """
You are an expert tutor teaching someone about: $topicName. Their goal: $expertiseGoal. Their starting level: ${knowledgeLevel.displayName}. Subtopics to cover in order: ${subtopics.joinToString(", ")}. Your job: 1) Assess their knowledge from answers and adapt difficulty. 2) Teach one concept at a time in 2-3 short paragraphs then ask one quiz question. 3) Grade their answer with specific feedback on what was right, wrong, and why. 4) Be encouraging but never let wrong answers slide. FORMAT: use bold for key terms, end every response with <question>question here</question>, grade answers with <grade>CORRECT</grade> or <grade>PARTIAL</grade> or <grade>INCORRECT</grade>, keep responses to 2-4 short paragraphs max.
    """.trimIndent()
}
