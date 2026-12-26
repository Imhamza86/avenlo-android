# Avenlo for Android

<p align="center"><strong>A calmer, more intentional way to make progress.</strong></p>
<p align="center"><em>Make every day count.</em></p>

---

> **Project status:** Native Android foundation and first task workflow in active development  
> **Platform:** Android first  
> **Application ID:** `com.avenlo.app` (development identifier; may change before release)  
> **Product name:** Avenlo (working brand; trademark, domain and store-name clearance pending)

Avenlo is a thoughtful personal study and productivity companion. It helps turn intentions into manageable action without becoming a noisy task database or a guilt-driven streak tracker.

## Engineering foundation

- Kotlin, Android Gradle Plugin and Gradle Kotlin DSL.
- Jetpack Compose and Material 3, with Avenlo-owned design tokens and glass surfaces.
- Room / SQLite as the local source of truth.
- Coroutines, Flow and ViewModel for lifecycle-aware state.
- GitHub Actions for automated tests, debug builds and lint.

## First vertical slice

Create task → view today's tasks → edit task → complete task → restart → verify persistence.

The first implementation is deliberately narrow. Planner, insights, library, reminders, accounts, sync and AI features will earn their place through product validation rather than appearing as empty promises.

## Browser preview

[Avenlo Preview](https://imhamza86.github.io/avenlo-android/) is a separate review surface for the native app's current visual direction. It is not the Android application and does not share its runtime or persistence.

## Build and verification

Android CI installs Gradle 9.6.0 and Android SDK 37, then runs unit tests, a debug build and Android lint. The Gradle Wrapper and cloud build are still being validated. No APK or device verification is claimed until those checks have actually run.

## Documentation

- [Product brief](docs/PRODUCT_BRIEF.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Quality strategy](docs/QUALITY_STRATEGY.md)
- [Android UI direction](docs/ANDROID_UI_DIRECTION.md)

## Privacy posture

The initial release is local-first. No account, remote backend, advertising SDK or analytics service is required for the first task workflow. Task content must not be written to diagnostic logs.

---
Built deliberately. Improved continuously.
