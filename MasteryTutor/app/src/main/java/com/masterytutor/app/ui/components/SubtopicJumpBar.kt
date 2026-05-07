package com.masterytutor.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.masterytutor.app.ui.theme.AccentYellow
import com.masterytutor.app.ui.theme.Background
import com.masterytutor.app.ui.theme.DividerColor
import com.masterytutor.app.ui.theme.Surface
import com.masterytutor.app.ui.theme.TextMuted
import com.masterytutor.app.ui.theme.TextPrimary

@Composable
fun SubtopicJumpBar(
    subtopics: List<String>,
    currentIndex: Int,
    onJump: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()

    LaunchedEffect(currentIndex) {
        if (currentIndex >= 0 && currentIndex < subtopics.size) {
            listState.animateScrollToItem(currentIndex)
        }
    }

    LazyRow(
        state = listState,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        itemsIndexed(subtopics) { index, subtopic ->
            val isSelected = index == currentIndex
            FilterChip(
                selected = isSelected,
                onClick = { onJump(index) },
                label = {
                    Text(
                        text = subtopic,
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = Surface,
                    labelColor = TextMuted,
                    selectedContainerColor = AccentYellow,
                    selectedLabelColor = Background,
                    disabledContainerColor = DividerColor,
                    disabledLabelColor = TextMuted
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = isSelected,
                    borderColor = DividerColor,
                    selectedBorderColor = AccentYellow,
                    borderWidth = 1.dp,
                    selectedBorderWidth = 1.dp
                )
            )
        }
    }
}
