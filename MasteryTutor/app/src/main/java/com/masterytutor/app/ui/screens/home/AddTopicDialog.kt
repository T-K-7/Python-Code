package com.masterytutor.app.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.masterytutor.app.domain.model.KnowledgeLevel
import com.masterytutor.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTopicDialog(
    onConfirm: (name: String, subtopics: String, goal: String, level: KnowledgeLevel) -> Unit,
    onDismiss: () -> Unit
) {
    var topicName by remember { mutableStateOf("") }
    var subtopics by remember { mutableStateOf("") }
    var expertiseGoal by remember { mutableStateOf("") }
    var selectedLevel by remember { mutableStateOf(KnowledgeLevel.SOME_KNOWLEDGE) }
    var levelDropdownExpanded by remember { mutableStateOf(false) }

    val isValid = topicName.isNotBlank() && subtopics.isNotBlank() && expertiseGoal.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Surface,
        titleContentColor = TextPrimary,
        title = {
            Text(
                text = "Add New Topic",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AccentYellow
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                MasteryTextField(
                    value = topicName,
                    onValueChange = { topicName = it },
                    label = "Topic Name",
                    placeholder = "e.g. Machine Learning"
                )
                MasteryTextField(
                    value = subtopics,
                    onValueChange = { subtopics = it },
                    label = "Subtopics (comma-separated)",
                    placeholder = "e.g. Basics, Neural Nets, Training, Deployment"
                )
                MasteryTextField(
                    value = expertiseGoal,
                    onValueChange = { expertiseGoal = it },
                    label = "Expertise Goal",
                    placeholder = "e.g. Be able to build and deploy ML models"
                )

                ExposedDropdownMenuBox(
                    expanded = levelDropdownExpanded,
                    onExpandedChange = { levelDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = selectedLevel.displayName,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Knowledge Level", color = TextMuted) },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = levelDropdownExpanded)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        colors = masteryTextFieldColors()
                    )
                    ExposedDropdownMenu(
                        expanded = levelDropdownExpanded,
                        onDismissRequest = { levelDropdownExpanded = false },
                        containerColor = Surface
                    ) {
                        KnowledgeLevel.entries.forEach { level ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = level.displayName,
                                        color = if (level == selectedLevel) AccentYellow else TextPrimary
                                    )
                                },
                                onClick = {
                                    selectedLevel = level
                                    levelDropdownExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(topicName, subtopics, expertiseGoal, selectedLevel) },
                enabled = isValid,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AccentYellow,
                    contentColor = Background,
                    disabledContainerColor = DividerColor,
                    disabledContentColor = TextMuted
                )
            ) {
                Text("Add Topic", fontWeight = FontWeight.SemiBold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = TextMuted)
            }
        }
    )
}

@Composable
private fun MasteryTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = TextMuted) },
        placeholder = { Text(placeholder, color = TextMuted.copy(alpha = 0.5f), fontSize = 12.sp) },
        modifier = Modifier.fillMaxWidth(),
        colors = masteryTextFieldColors()
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun masteryTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = TextPrimary,
    unfocusedTextColor = TextPrimary,
    focusedBorderColor = AccentYellow,
    unfocusedBorderColor = DividerColor,
    cursorColor = AccentYellow,
    focusedLabelColor = AccentYellow
)
