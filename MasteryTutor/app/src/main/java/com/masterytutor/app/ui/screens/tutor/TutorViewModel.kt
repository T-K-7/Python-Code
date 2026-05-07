package com.masterytutor.app.ui.screens.tutor

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.masterytutor.app.data.repository.TopicRepository
import com.masterytutor.app.domain.model.Message
import com.masterytutor.app.domain.model.Topic
import com.masterytutor.app.domain.usecase.GetMessagesUseCase
import com.masterytutor.app.domain.usecase.NewSessionUseCase
import com.masterytutor.app.domain.usecase.SendMessageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TutorViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getMessages: GetMessagesUseCase,
    private val sendMessage: SendMessageUseCase,
    private val newSession: NewSessionUseCase,
    private val topicRepository: TopicRepository
) : ViewModel() {

    data class UiState(
        val topic: Topic? = null,
        val messages: List<Message> = emptyList(),
        val inputText: String = "",
        val isTyping: Boolean = false,
        val error: String? = null,
        val currentSubtopicIndex: Int = 0,
        val showNewSessionDialog: Boolean = false
    )

    private val topicId: String = checkNotNull(savedStateHandle["topicId"])
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            topicRepository.getById(topicId)?.let { topic ->
                _uiState.update { it.copy(topic = topic) }
            }
        }
        viewModelScope.launch {
            getMessages(topicId).collect { messages ->
                _uiState.update { it.copy(messages = messages) }
            }
        }
    }

    fun onInputChanged(text: String) = _uiState.update { it.copy(inputText = text) }

    fun onSendMessage() {
        val text = _uiState.value.inputText.trim()
        if (text.isBlank() || _uiState.value.isTyping) return

        _uiState.update { it.copy(inputText = "", isTyping = true, error = null) }

        viewModelScope.launch {
            sendMessage(topicId, text).fold(
                onSuccess = { _uiState.update { it.copy(isTyping = false) } },
                onFailure = { e ->
                    _uiState.update {
                        it.copy(isTyping = false, error = e.message ?: "Unknown error")
                    }
                }
            )
        }
    }

    fun onJumpToSubtopic(index: Int) {
        _uiState.update { it.copy(currentSubtopicIndex = index) }
        val topic = _uiState.value.topic ?: return
        val subtopic = topic.subtopics.getOrNull(index) ?: return
        val msg = "Let's focus on: $subtopic"
        _uiState.update { it.copy(inputText = msg) }
        onSendMessage()
    }

    fun onNewSession() {
        _uiState.update { it.copy(showNewSessionDialog = false) }
        viewModelScope.launch { newSession(topicId) }
    }

    fun requestNewSession() = _uiState.update { it.copy(showNewSessionDialog = true) }
    fun cancelNewSession() = _uiState.update { it.copy(showNewSessionDialog = false) }
    fun dismissError() = _uiState.update { it.copy(error = null) }
}
