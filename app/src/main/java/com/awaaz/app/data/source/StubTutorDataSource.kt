package com.awaaz.app.data.source

import com.awaaz.app.data.model.TutorRequest
import com.awaaz.app.data.model.TutorResponse
import kotlinx.coroutines.delay

/**
 * Offline stand-in used by the scaffold so the full loop runs without an API key.
 *
 * Replace with a real hosted-API data source in the "+ AI loop" phase
 * (Retrofit + OkHttp are already on the classpath). This deliberately mimics
 * network latency so the loading states get exercised during development.
 */
class StubTutorDataSource : TutorDataSource {
    override suspend fun correct(request: TutorRequest): TutorResponse {
        delay(900) // pretend we hit the network
        val said = request.userUtterance.trim().ifBlank { "…" }
        return TutorResponse(
            correctedEnglish = "I would like to say: \"$said\".",
            guidance = "Good attempt! Try speaking a little slower and stress the " +
                "first word. You're doing great — keep going.",
        )
    }
}
