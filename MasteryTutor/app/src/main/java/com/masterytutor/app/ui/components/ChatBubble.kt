package com.masterytutor.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.masterytutor.app.domain.model.GradeResult
import com.masterytutor.app.domain.model.Message
import com.masterytutor.app.ui.theme.*

@Composable
fun ChatBubble(message: Message, modifier: Modifier = Modifier) {
    val isUser = message.isUser

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 4.dp),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Column(
            modifier = Modifier.widthIn(max = 310.dp),
            horizontalAlignment = if (isUser) Alignment.End else Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (!isUser && message.gradeResult != GradeResult.NONE) {
                GradeBadge(grade = message.gradeResult)
            }

            Surface(
                color = if (isUser) UserBubble else AiBubble,
                shape = RoundedCornerShape(
                    topStart = if (isUser) 16.dp else 4.dp,
                    topEnd = if (isUser) 4.dp else 16.dp,
                    bottomStart = 16.dp,
                    bottomEnd = 16.dp
                )
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val cleanText = message.cleanContent
                    if (cleanText.isNotEmpty()) {
                        if (isUser) {
                            Text(
                                text = cleanText,
                                color = TextPrimary,
                                fontSize = 14.sp,
                                fontStyle = FontStyle.Italic,
                                lineHeight = 20.sp
                            )
                        } else {
                            Text(
                                text = parseMarkdownBold(cleanText),
                                color = TextPrimary,
                                fontSize = 14.sp,
                                lineHeight = 20.sp
                            )
                        }
                    }
                }
            }

            message.questionText?.let { question ->
                if (question.isNotEmpty()) {
                    QuestionBox(question = question)
                }
            }
        }
    }
}

private fun parseMarkdownBold(text: String) = buildAnnotatedString {
    val boldRegex = Regex("""\*\*(.*?)\*\*""")
    var lastEnd = 0
    boldRegex.findAll(text).forEach { match ->
        if (match.range.first > lastEnd) {
            append(text.substring(lastEnd, match.range.first))
        }
        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = AccentYellow)) {
            append(match.groupValues[1])
        }
        lastEnd = match.range.last + 1
    }
    if (lastEnd < text.length) {
        append(text.substring(lastEnd))
    }
}
