package com.awaaz.app.data.repository

import com.awaaz.app.data.model.TutorRequest
import com.awaaz.app.data.model.TutorResult
import com.awaaz.app.data.source.TutorDataSource
import java.io.IOException

/**
 * Default repository. Delegates to whatever [TutorDataSource] it is given
 * (hosted API today, on-device Gemma tomorrow) and maps failures into the
 * UI-friendly [TutorResult] type so screens never deal with raw exceptions.
 */
class AiTutorRepository(
    private val dataSource: TutorDataSource,
) : TutorRepository {

    override suspend fun getCorrection(request: TutorRequest): TutorResult {
        return try {
            TutorResult.Success(dataSource.correct(request))
        } catch (e: IOException) {
            // No / weak network — Bharat-first graceful degradation (§9).
            TutorResult.Error(TutorResult.ErrorKind.NETWORK)
        } catch (e: Exception) {
            TutorResult.Error(TutorResult.ErrorKind.GENERIC)
        }
    }
}
