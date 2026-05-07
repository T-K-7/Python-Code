package com.masterytutor.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.masterytutor.app.ui.theme.*

@Composable
fun ApiKeyDialog(
    onConfirm: (String) -> Unit
) {
    var apiKey by remember { mutableStateOf("") }
    var showKey by remember { mutableStateOf(false) }
    val isValid = apiKey.trim().startsWith("sk-ant-") || apiKey.trim().length > 20

    AlertDialog(
        onDismissRequest = {},
        containerColor = Surface,
        titleContentColor = TextPrimary,
        textContentColor = TextPrimary,
        title = {
            Column {
                Text(
                    text = "🎓 Welcome to Mastery Tutor",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AccentYellow
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Enter your Anthropic API Key",
                    fontSize = 14.sp,
                    color = TextMuted
                )
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Your API key will be stored securely on-device using the Android Keystore. It never leaves your device.",
                    fontSize = 13.sp,
                    color = TextMuted,
                    lineHeight = 18.sp
                )
                OutlinedTextField(
                    value = apiKey,
                    onValueChange = { apiKey = it },
                    label = { Text("API Key", color = TextMuted) },
                    placeholder = { Text("sk-ant-...", color = TextMuted.copy(alpha = 0.5f)) },
                    visualTransformation = if (showKey) VisualTransformation.None
                                          else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    trailingIcon = {
                        IconButton(onClick = { showKey = !showKey }) {
                            Icon(
                                imageVector = if (showKey) Icons.Default.VisibilityOff
                                              else Icons.Default.Visibility,
                                contentDescription = if (showKey) "Hide key" else "Show key",
                                tint = TextMuted
                            )
                        }
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedBorderColor = AccentYellow,
                        unfocusedBorderColor = DividerColor,
                        cursorColor = AccentYellow
                    )
                )
                Text(
                    text = "Get your key at console.anthropic.com",
                    fontSize = 11.sp,
                    color = TextMuted
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { if (isValid) onConfirm(apiKey.trim()) },
                enabled = isValid,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AccentYellow,
                    contentColor = Background,
                    disabledContainerColor = DividerColor,
                    disabledContentColor = TextMuted
                )
            ) {
                Text("Start Learning", fontWeight = FontWeight.SemiBold)
            }
        }
    )
}
