package com.awaaz.app.data.source

import com.awaaz.app.data.model.TutorRequest
import com.awaaz.app.data.model.TutorResponse

/**
 * The swap point of the whole architecture.
 *
 * A [TutorDataSource] knows how to turn a [TutorRequest] into a [TutorResponse].
 * - Phase 1: an implementation that calls a hosted LLM API over HTTPS.
 * - Phase 2: an implementation that runs on-device Gemma (MediaPipe / TF Lite).
 *
 * Because the Repository depends only on this interface, swapping engines later
 * touches nothing in the UI or ViewModels (Tech Reference §4, §5).
 */
interface TutorDataSource {
    suspend fun correct(request: TutorRequest): TutorResponse
}
