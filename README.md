# Awaaz

An English-upskilling Android app for first-time and low-literacy users in Bharat
(tier 2/3 India). Speak in your own language; Awaaz helps you say it in English —
voice-first, built for budget phones on weak networks.

> **One-sentence philosophy:** Native Kotlin + Compose with a clean MVVM seam at
> the Repository, so we prove the magic on a free hosted API today and swap in
> on-device Gemma tomorrow — without rewriting the app.

## Stack

| Layer | Choice |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose (Material 3) |
| Architecture | MVVM + Repository seam |
| Navigation | Navigation-Compose |
| Async | Coroutines + Flow |
| JSON | Kotlinx Serialization |
| Networking | Retrofit + OkHttp (Phase 1 hosted-API layer) |
| Voice | Android `SpeechRecognizer` / `TextToSpeech` (wired in the AI-loop phase) |

- `minSdk 24` (Android 7.0) → covers budget tier-2/3 devices
- `compileSdk` / `targetSdk` 35

## Project structure

```
app/src/main/java/com/awaaz/app/
├── MainActivity.kt          # Single-activity Compose host
├── AwaazApplication.kt
├── di/ServiceLocator.kt     # Tiny manual DI — the Phase 1 → 2 swap point
├── data/
│   ├── model/               # TutorRequest / TutorResponse / TutorResult
│   ├── source/              # TutorDataSource (interface) + StubTutorDataSource
│   └── repository/          # TutorRepository (interface) + AiTutorRepository
└── ui/
    ├── theme/               # Color, Type, Theme
    ├── navigation/          # AwaazNavHost + Routes
    ├── components/          # BigButton, ChoiceCard, MicButton, AudioPlaybackButton
    └── screens/             # onboarding · home · learning · progress
```

### The Repository seam (the important bit)

`ViewModel → TutorRepository → TutorDataSource`. ViewModels and UI depend only on
the `TutorRepository` interface. Today the data source is an offline stub; in
Phase 1 it becomes a hosted-API call (Gemini/Groq), and in Phase 2 an on-device
Gemma model — **none of which touches the UI or ViewModels.** The single line
that picks the engine lives in `di/ServiceLocator.kt`.

## Building

Requires the Android SDK and Android Studio (or the command-line SDK tools).

1. Create `local.properties` with your SDK location:
   ```
   sdk.dir=/path/to/Android/Sdk
   ```
2. Build / run:
   ```
   ./gradlew assembleDebug
   ```
   or open the project in Android Studio and Run.

The Gradle wrapper pins Gradle 8.11.1; AGP 8.7.3 / Kotlin 2.0.21 (see
`gradle/libs.versions.toml`).

## Status — Phase 1 scaffold

- ✅ Project + Gradle (version catalog) + wrapper
- ✅ MVVM + Repository seam with an offline stub data source
- ✅ Compose UI: Onboarding → Home → Learning loop → Progress
- ✅ Loading / network-error states (Bharat-first graceful degradation)
- ⬜ Real hosted-LLM data source (Retrofit deps already on the classpath)
- ⬜ Voice in/out (`SpeechRecognizer` / `TextToSpeech`)
- ⬜ DataStore persistence (streaks/sessions)

See [`docs/TECH_REFERENCE.md`](docs/TECH_REFERENCE.md) for the full technical reference.
