# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

**ToDay** (`com.reasonf.today`) is an Android app for people with dementia. It displays the current date and time in large text (Japanese locale) and reads it aloud via TTS when the screen is tapped. The UX priority is high contrast, large text, and minimal cognitive load.

The `everything-today/` subdirectory is the **everything-claude-code** plugin repo — a separate project providing agents/skills/hooks. It is not part of the Android app.

## Commands

```bash
# Build debug APK
./gradlew assembleDebug

# Run unit tests
./gradlew test

# Run a single test class
./gradlew test --tests "com.reasonf.today.ExampleUnitTest"

# Run instrumented tests (requires connected device/emulator)
./gradlew connectedAndroidTest

# Lint
./gradlew lint

# Build + test (CI equivalent)
./gradlew build
```

## Architecture

Single-module Android app (`:app`), Kotlin + Jetpack Compose + Material3.

```
TodayApplication          — Application class; holds TtsManager as a lazy singleton
└── TtsManager            — Android TextToSpeech wrapper with pending-message queue
                            (queues speak() calls made before TTS init completes)

MainActivity              — ComponentActivity; gets TtsManager from Application
└── HomeScreen            — Compose UI; re-reads the clock every 10s via LaunchedEffect
                            and again on ON_RESUME (LifecycleEventEffect), so the date
                            is never stale after the app was backgrounded overnight.
                            Renders with auto-sizing BasicText; calls onSpeak on tap
    └── DateTexts.kt      — pure formatting layer (no Compose/TTS deps): Language enum,
                            DateTexts data class, formatDateTexts(Date, Language).
                            All display/speech wording lives here and is unit-tested.
```

**Formatting rule**: never format dates inside a Composable. Add or change wording in
`DateTexts.kt` and cover it in `DateTextsTest` — that is the only place `SimpleDateFormat`
may appear.

**Data flow**: `TodayApplication` owns `TtsManager` → `MainActivity` passes `ttsManager.speak` as a lambda → `HomeScreen` calls it on tap. No ViewModel or StateFlow — the home screen manages its own clock state locally.

## Key Dependencies

Defined in `gradle/libs.versions.toml`. Room, WorkManager, Navigation Compose, Glance (app widget), Turbine, and coroutines-test are declared in the version catalog but **not yet wired into `app/build.gradle.kts`** — add them there when implementing those features.

`lifecycle-runtime-compose` 2.9.0 **is** wired in — it provides `LifecycleEventEffect`, used by `HomeScreen` to refresh the clock on resume.

| Library | Purpose |
|---------|---------|
| Compose BOM 2026.02.01 | UI |
| Material3 | Design system |
| Room 2.7.1 | Local database (future task storage) |
| WorkManager 2.10.1 | Background scheduling (future alarms) |
| Glance 1.1.1 | App widget (future) |
| Turbine 1.2.0 | Flow testing |

## KSP / Room

KSP plugin (`ksp = "2.2.10-2.0.2"`) is in the version catalog. To activate Room:
1. Add `alias(libs.plugins.ksp)` to `app/build.gradle.kts` plugins block.
2. Add `implementation(libs.room.runtime)`, `implementation(libs.room.ktx)`, `ksp(libs.room.compiler)` to dependencies.

## Conventions

- `val` over `var`; `data class` + `.copy()` for state updates — no in-place mutation.
- Never use `!!`; prefer `?.`, `?:`, or `requireNotNull()`.
- Sealed interfaces for UI state; exhaustive `when` with no `else` branch.
- Use `runTest` + Turbine for ViewModel/Flow tests; prefer hand-written fakes over mocks.
- `kotlin.code.style=official` is set in `gradle.properties`.
- Target audience is dementia care — keep UI minimal, text large, interactions single-tap.
