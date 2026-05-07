package com.masterytutor.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.masterytutor.app.data.local.prefs.SecurePrefs
import com.masterytutor.app.domain.model.KnowledgeLevel
import com.masterytutor.app.domain.model.Topic
import com.masterytutor.app.domain.usecase.AddTopicUseCase
import com.masterytutor.app.domain.usecase.DeleteTopicUseCase
import com.masterytutor.app.domain.usecase.GetTopicsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getTopics: GetTopicsUseCase,
    private val addTopic: AddTopicUseCase,
    private val deleteTopic: DeleteTopicUseCase,
    private val securePrefs: SecurePrefs
) : ViewModel() {

    data class UiState(
        val topics: List<Topic> = emptyList(),
        val showAddDialog: Boolean = false,
        val showApiKeyDialog: Boolean = false,
        val topicToDelete: Topic? = null,
        val isLoading: Boolean = false
    )

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        if (!securePrefs.hasApiKey()) {
            _uiState.update { it.copy(showApiKeyDialog = true) }
        }
        loadTopics()
    }

    private fun loadTopics() {
        viewModelScope.launch {
            getTopics().collect { topics ->
                _uiState.update { it.copy(topics = topics) }
            }
        }
    }

    fun onApiKeySaved(key: String) {
        securePrefs.saveApiKey(key)
        _uiState.update { it.copy(showApiKeyDialog = false) }
        maybeAddStarterTopic()
    }

    private fun maybeAddStarterTopic() {
        if (securePrefs.isFirstLaunch()) {
            viewModelScope.launch {
                addTopic(
                    name = "AI Agents for Small Businesses",
                    subtopics = listOf(
                        "Fundamentals", "Tools & APIs", "Workflows",
                        "Prompting", "Deployment", "Use Cases"
                    ),
                    expertiseGoal = "Be able to build and deploy AI agents for small business clients",
                    knowledgeLevel = KnowledgeLevel.SOME_KNOWLEDGE
                )
                securePrefs.markFirstLaunchComplete()
            }
        }
    }

    fun onAddTopicConfirmed(
        name: String,
        subtopicsRaw: String,
        expertiseGoal: String,
        knowledgeLevel: KnowledgeLevel
    ) {
        val subtopics = subtopicsRaw.split(",").map { it.trim() }.filter { it.isNotEmpty() }
        viewModelScope.launch {
            addTopic(
                name = name,
                subtopics = subtopics,
                expertiseGoal = expertiseGoal,
                knowledgeLevel = knowledgeLevel
            )
            _uiState.update { it.copy(showAddDialog = false) }
        }
    }

    fun onDeleteConfirmed(topicId: String) {
        viewModelScope.launch {
            deleteTopic(topicId)
            _uiState.update { it.copy(topicToDelete = null) }
        }
    }

    fun openAddDialog() = _uiState.update { it.copy(showAddDialog = true) }
    fun closeAddDialog() = _uiState.update { it.copy(showAddDialog = false) }
    fun requestDelete(topic: Topic) = _uiState.update { it.copy(topicToDelete = topic) }
    fun cancelDelete() = _uiState.update { it.copy(topicToDelete = null) }
}
