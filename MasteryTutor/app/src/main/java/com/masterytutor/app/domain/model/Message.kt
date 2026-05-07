package com.masterytutor.app.domain.model

data class Message(
    val id: String,
    val topicId: String,
    val role: String,
    val content: String,
    val timestamp: Long
) {
    val isUser: Boolean get() = role == "user"
    val isAssistant: Boolean get() = role == "assistant"

    val gradeResult: GradeResult get() {
        val match = Regex("""<grade>(CORRECT|PARTIAL|INCORRECT)</grade>""")
            .find(content)?.groupValues?.get(1)
        return when (match) {
            "CORRECT" -> GradeResult.CORRECT
            "PARTIAL" -> GradeResult.PARTIAL
            "INCORRECT" -> GradeResult.INCORRECT
            else -> GradeResult.NONE
        }
    }

    val questionText: String? get() {
        return Regex("""<question>(.*?)</question>""", RegexOption.DOT_MATCHES_ALL)
            .find(content)?.groupValues?.get(1)?.trim()
    }

    val cleanContent: String get() {
        return content
            .replace(Regex("""<grade>(CORRECT|PARTIAL|INCORRECT)</grade>"""), "")
            .replace(Regex("""<question>.*?</question>""", RegexOption.DOT_MATCHES_ALL), "")
            .trim()
    }
}

enum class GradeResult {
    CORRECT, PARTIAL, INCORRECT, NONE
}
