package com.awaaz.app.data.model

import kotlinx.serialization.Serializable

/**
 * A single turn the user gives the tutor: what they said, and the language
 * they said it in. Kept tiny on purpose — low-data by default (Section 9).
 */
@Serializable
data class TutorRequest(
    val userUtterance: String,
    val sourceLanguage: String = "hi", // ISO code; Hindi is our first target.
)

/**
 * The tutor's reply: the corrected English plus gentle, encouraging guidance.
 * This shape is intentionally model-agnostic so the same type flows whether the
 * answer came from a hosted API (Phase 1) or on-device Gemma (Phase 2).
 */
@Serializable
data class TutorResponse(
    val correctedEnglish: String,
    val guidance: String,
)

/** Wraps a tutor call so the UI can render loading / success / error distinctly. */
sealed interface TutorResult {
    data object Loading : TutorResult
    data class Success(val response: TutorResponse) : TutorResult
    data class Error(val kind: ErrorKind) : TutorResult

    enum class ErrorKind { NETWORK, GENERIC }
}
