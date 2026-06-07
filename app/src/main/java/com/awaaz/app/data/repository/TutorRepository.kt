package com.awaaz.app.data.repository

import com.awaaz.app.data.model.TutorRequest
import com.awaaz.app.data.model.TutorResult

/**
 * The seam. ViewModels depend on this interface only — never on a concrete
 * data source — so the AI engine can change underneath without UI rewrites.
 */
interface TutorRepository {
    suspend fun getCorrection(request: TutorRequest): TutorResult
}
