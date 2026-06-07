package com.awaaz.app.di

import com.awaaz.app.data.repository.AiTutorRepository
import com.awaaz.app.data.repository.TutorRepository
import com.awaaz.app.data.source.StubTutorDataSource
import com.awaaz.app.data.source.TutorDataSource

/**
 * Tiny manual DI container. Deliberately not Hilt — the prototype favours fewer
 * moving parts (Tech Reference §1). One place wires the data source into the
 * repository, so flipping Phase 1 → Phase 2 is a single-line change here.
 */
object ServiceLocator {

    // Phase 1: offline stub. Swap for a hosted-API data source, then later an
    // on-device Gemma data source — nothing above this line needs to change.
    private val tutorDataSource: TutorDataSource by lazy { StubTutorDataSource() }

    val tutorRepository: TutorRepository by lazy { AiTutorRepository(tutorDataSource) }
}
