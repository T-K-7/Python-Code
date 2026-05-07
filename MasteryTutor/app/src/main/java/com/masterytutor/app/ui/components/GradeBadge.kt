package com.masterytutor.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.masterytutor.app.domain.model.GradeResult
import com.masterytutor.app.ui.theme.GradeCorrect
import com.masterytutor.app.ui.theme.GradeIncorrect
import com.masterytutor.app.ui.theme.GradePartial

@Composable
fun GradeBadge(grade: GradeResult, modifier: Modifier = Modifier) {
    if (grade == GradeResult.NONE) return

    val (label, color) = when (grade) {
        GradeResult.CORRECT -> "✓ CORRECT" to GradeCorrect
        GradeResult.PARTIAL -> "~ PARTIAL" to GradePartial
        GradeResult.INCORRECT -> "✗ INCORRECT" to GradeIncorrect
        GradeResult.NONE -> return
    }

    Surface(
        modifier = modifier,
        color = color.copy(alpha = 0.15f),
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, color.copy(alpha = 0.7f))
    ) {
        Text(
            text = label,
            color = color,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}
