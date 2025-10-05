package com.aj.itchatbot.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aj.itchatbot.data.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class ChatUiState(
    val prompt: String = "",
    val isLoading: Boolean = false,
    val answer: String = "",
    val error: String? = null
)

class ChatViewModel(
    private val repo: ChatRepository = ChatRepository()
) : ViewModel() {

    private val _ui = MutableStateFlow(ChatUiState())
    val ui: StateFlow<ChatUiState> = _ui

    fun onPromptChange(newValue: String) {
        _ui.value = _ui.value.copy(prompt = newValue)
    }

    fun ask() {
        val q = _ui.value.prompt.trim()
        if (q.isEmpty()) {
            _ui.value = _ui.value.copy(error = "Prompt cannot be empty")
            return
        }
        _ui.value = _ui.value.copy(isLoading = true, error = null, answer = "")
        viewModelScope.launch {
            val result = repo.ask(q)
            _ui.value = if (result.isSuccess) {
                _ui.value.copy(isLoading = false, answer = result.getOrThrow())
            } else {
                _ui.value.copy(isLoading = false, error = result.exceptionOrNull()?.message ?: "Unknown error")
            }
        }
    }

    fun planStudy() {
        val q = _ui.value.prompt.trim()
        if (q.isEmpty()) {
            _ui.value = _ui.value.copy(error = "Please enter details for the plan")
            return
        }
        _ui.value = _ui.value.copy(isLoading = true, error = null, answer = "")
        viewModelScope.launch {
            val result = repo.plan(q)
            _ui.value = if (result.isSuccess) {
                _ui.value.copy(isLoading = false, answer = result.getOrThrow())
            } else {
                _ui.value.copy(isLoading = false, error = result.exceptionOrNull()?.message ?: "Unknown error")
            }
        }
    }

    fun clearError() { _ui.value = _ui.value.copy(error = null) }
}