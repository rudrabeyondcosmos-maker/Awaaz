# Tech Stack & Architecture
### English Upskilling App — Technical Reference v0.1
> The engineering companion to the project brief. Defines what we build with, why, and how it fits together. A living document — revisit as we learn.
---
## 1. Guiding Technical Principles
- **Prove first, optimize later.** Cheapest engine that proves the magic, then optimize cost/performance.
- **Reduce complexity for the prototype.** Every choice should make the first build faster, not "more correct."
- **Bootstrapped reality.** Near-zero running cost. Free tiers wherever possible.
- **Build for low-end phones & weak networks** from day one (our users, our market).
- **Version control from line one.** Git repo before any code.
---
## 2. The Stack at a Glance
| Layer | Choice | Why |
|---|---|---|
| **Language** | Kotlin | Modern Android standard; Srijan knows Android Studio |
| **UI Toolkit** | Jetpack Compose | Declarative, fast to iterate, less boilerplate than XML |
| **Architecture** | MVVM | Android-standard, clean separation, testable |
| **Networking** | Retrofit + OkHttp | Industry standard for REST/API calls |
| **JSON parsing** | Kotlinx Serialization (or Moshi) | Lightweight, Kotlin-native |
| **Async** | Coroutines + Flow | Native Kotlin concurrency |
| **Local storage** | DataStore (later) | Lightweight key-value; only when needed |
| **AI — Phase 1** | Hosted API (Gemini free tier / Groq) | Fast, near-zero cost, proves the loop |
| **AI — Phase 2** | On-device Gemma (MediaPipe / TF Lite) | Zero API cost, offline, scalable |
| **Voice in** | Android SpeechRecognizer | Built-in speech-to-text |
| **Voice out** | Android TextToSpeech | Built-in text-to-speech |
| **Version control** | Git + Claude Code | VC from day one, AI-assisted dev |
| **Build/run** | Android Studio (local) | We have the tooling; no online compiler needed |
---
## 3. Frontend — Kotlin + Jetpack Compose
**Why Compose over XML:** declarative UI means we describe *what* the screen looks like for a given state, and it updates automatically. Far faster to iterate during a prototype where the UI changes constantly. Less boilerplate, fewer files, quicker experiments.
**Why native over Flutter/React Native:** Srijan already knows Android Studio. Learning a cross-platform framework mid-sprint adds risk and slows the prototype. We stay on familiar ground. (Cross-platform can be reconsidered *after* validation if iOS matters.)
**UI structure (loose):**
- `ui/` — Compose screens & reusable components
- `ui/theme/` — colors, typography, shapes (our design language lives here)
- One composable per screen (Onboarding, Home, LearningLoop, Progress)
- Shared components: big buttons, choice cards, mic button, audio-playback button
---
## 4. Architecture — MVVM (Model-View-ViewModel)
Keeps the prototype clean and prevents spaghetti as it grows.

```
UI (Compose screens)
   ↕  observes state / sends events
ViewModel (holds screen state + session/profile, calls repository)
   ↕
Repository (decides: call AI API; later, call on-device model)
   ↕
Data sources (AI API now → on-device Gemma later)
```

**Why this matters for us specifically:** the Repository layer is the seam. In Phase 1 it calls a hosted API; in Phase 2 we swap in on-device Gemma **without touching the UI or ViewModels.** Designing this boundary now is what makes the future migration painless. This is the single most important architectural decision in the prototype.
---
## 5. The AI Engine — Two Phases (Critical)
### Phase 1 — Prototype (prove the magic)
- **What:** call a hosted LLM API over HTTPS.
- **Options:** Gemini free tier, or Groq (fast free inference).
- **Flow:** app sends user's regional-language input + a tutor-style prompt → API returns corrected English + gentle guidance → app displays + speaks it.
- **Why:** working product in days, near-zero cost, no model-on-device complexity yet.
- **Owner:** Aman designs the prompt + integration; Srijan wires the UI to it.
### Phase 2 — Real product (kill costs, go offline)
- **What:** run a small on-device model (**Gemma**) via **MediaPipe LLM Inference** or **TensorFlow Lite**.
- **Why:** zero API cost forever, works offline (huge for weak-network tier 2/3 users), privacy, scales without per-call billing.
- **Cost of this path:** model size (hundreds of MB–GB), device RAM limits on budget phones, inference speed tuning, setup complexity.
- **When:** only AFTER the loop is validated, so Aman builds toward a known target.
> ⚠️ **The trap we avoid:** wrestling Gemma onto a phone *before* knowing the loop is compelling. The MVVM Repository seam (Section 4) is what lets us defer this safely.
### The prompt is a core asset
The tutor-tone correction lives in the **prompt** (Phase 1) and later the **fine-tuning/prompt** (Phase 2). This is product IP, not just config. Version it, test it, refine it deliberately.
---
## 6. Voice — First-Class, Not an Add-On
Our research says voice is foundational for low-literacy/first-time users.
- **Speech-to-text:** Android's built-in `SpeechRecognizer` (free, on-device on many phones, supports Indian languages).
- **Text-to-speech:** Android's built-in `TextToSpeech` (free, lets users *hear* correct English pronunciation — a key learning feature).
- **Prototype scope:** use the built-in APIs first. Only consider third-party voice services if the built-ins prove inadequate for our regional languages.
---
## 7. Data & State (Keep It Minimal)
- **Prototype:** hold profile + session state in the ViewModel (in-memory). No database.
- **When persistence is needed** (e.g. remember the user, track streaks): add **DataStore** (lightweight) — not a full database yet.
- **Add a real local DB (Room) only when** we have features that genuinely need structured, queryable, persistent data. Not before.
---
## 8. Project & Workflow Setup
1. **Git repo** — created first, before any code.
2. **Android Studio project** — Kotlin + Compose, empty Compose Activity template.
3. **Claude Code** — connected to the repo for AI-assisted development.
4. **Build & run locally** — emulator + at least one real budget Android device (test on what our users actually own).
5. **Branching (light):** `main` stays runnable; feature branches for new screens. Keep it simple for two people.
---
## 9. Performance & Network (Bharat-First Engineering)
- **Low-data by default** — minimize payload sizes on API calls.
- **Progressive loading** — show something instantly; never a blank frozen screen.
- **Graceful offline/weak-network states** — clear, friendly messaging in regional language when the network fails (Phase 1); Phase 2's on-device model removes this dependency entirely.
- **Test on a real low-end phone**, not just a high-spec emulator. Our users' experience ≠ our dev machine's experience.
- **Keep the APK lean** in Phase 1 (the on-device model in Phase 2 will add size — budget for it then).
---
## 10. What We Are Deliberately NOT Doing Yet
- ❌ No backend server (the AI API is our only "backend" in Phase 1).
- ❌ No user accounts / login (play-first; add only when needed).
- ❌ No database (in-memory → DataStore → Room, only as needed).
- ❌ No on-device model yet (Phase 2).
- ❌ No cross-platform framework (native Android first).
- ❌ No payments/monetization (validate the product first).
Each of these is a deliberate deferral to protect prototype speed — not an oversight.
---
## 11. Open Technical Questions (Resolve As We Go)
- Which hosted API for Phase 1 — Gemini free tier or Groq? (Test both for quality + speed on Hindi→English tutoring.)
- Does Android's built-in `SpeechRecognizer` handle our target regional language well enough? (Test early.)
- Which Gemma variant is realistic for budget-phone RAM in Phase 2?
- Does Aman have prior on-device model experience? (Derisks the Phase 2 timeline.)
- Devanagari rendering in Compose — any font/display issues to solve early?
---
## The One-Sentence Tech Philosophy
**"Native Kotlin + Compose with a clean MVVM seam at the Repository, so we prove the magic on a free hosted API today and swap in on-device Gemma tomorrow — without rewriting the app — all engineered for budget phones on weak networks."**
