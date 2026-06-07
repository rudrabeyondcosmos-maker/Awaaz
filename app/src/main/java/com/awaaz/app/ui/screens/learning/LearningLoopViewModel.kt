package com.awaaz.app.ui.screens.learning

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.awaaz.app.data.model.TutorRequest
import com.awaaz.app.data.model.TutorResult
import com.awaaz.app.data.repository.TutorRepository
import com.awaaz.app.di.ServiceLocator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Screen state for the learning loop. The View (Compose) only ever observes
 * this — it never touches the repository directly (MVVM, Tech Reference §4).
 */
data class LearningUiState(
    val spokenText: String = "",
    val result: TutorResult? = null,
    val sessionTurns: Int = 0,
)

class LearningLoopViewModel(
    private val repository: TutorRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LearningUiState())
    val uiState: StateFlow<LearningUiState> = _uiState.asStateFlow()

    /** Called when speech-to-text (or manual input) produces an utterance. */
    fun onUtterance(text: String) {
        _uiState.update { it.copy(spokenText = text) }
    }

    /** Sends the current utterance to the tutor and streams the result to UI. */
    fun submit() {
        val text = _uiState.value.spokenText.trim()
        if (text.isEmpty()) return

        _uiState.update { it.copy(result = TutorResult.Loading) }
        viewModelScope.launch {
            val result = repository.getCorrection(TutorRequest(userUtterance = text))
            _uiState.update {
                it.copy(
                    result = result,
                    sessionTurns = if (result is TutorResult.Success) {
                        it.sessionTurns + 1
                    } else {
                        it.sessionTurns
                    },
                )
            }
        }
    }

    /** Clears the current turn so the user can speak again. */
    fun next() {
        _uiState.update { it.copy(spokenText = "", result = null) }
    }

    companion object {
        /** Factory wiring the repository from the ServiceLocator. */
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return LearningLoopViewModel(ServiceLocator.tutorRepository) as T
            }
        }
    }
}
