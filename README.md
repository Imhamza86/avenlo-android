# Avenlo

<p align="center">
  <strong>A quiet instrument for seeing what matters today.</strong><br>
  <sub>Android-first · Local-first · Kotlin · Jetpack Compose</sub>
</p>

<p align="center">
  <a href="https://github.com/Imhamza86/avenlo-android/actions/workflows/android-ci.yml"><img alt="Android CI" src="https://github.com/Imhamza86/avenlo-android/actions/workflows/android-ci.yml/badge.svg"></a>
  <a href="https://github.com/Imhamza86/avenlo-android/actions/workflows/deploy-pages.yml"><img alt="Preview deployment" src="https://github.com/Imhamza86/avenlo-android/actions/workflows/deploy-pages.yml/badge.svg"></a>
  <a href="https://github.com/Imhamza86/avenlo-android/actions/workflows/preview-ci.yml"><img alt="Preview CI" src="https://github.com/Imhamza86/avenlo-android/actions/workflows/preview-ci.yml/badge.svg"></a>
  <a href="https://imhamza86.github.io/avenlo-android/"><img alt="Interactive preview" src="https://img.shields.io/badge/preview-interactive-A8C9B8"></a>
</p>

---

## Product

Avenlo is a personal study and productivity workspace designed to make the next meaningful action easier to see, start and finish. It should feel calm and tactile—not like a project-management dashboard, a streak machine or a notification funnel.

The product is being developed as a native Android application. A browser companion is published alongside it so the interface and interaction model can be reviewed from a phone without installing a build.

**Avenlo is a working product name.** Brand identity, trademark, domain and app-store clearance are not yet complete. The current wordmark is typographic placeholder treatment, not a final logo.

## Explore the current build

- **[Open the interactive Avenlo Today preview](https://imhamza86.github.io/avenlo-android/)** — add, edit, complete and reopen tasks in a mobile-first browser companion. Preview data is stored locally in that browser and is separate from Android Room.
- **[Inspect the Android source](app/src/main/)** — Kotlin, Compose UI, Room persistence and task workflow.
- **[Follow Android CI](https://github.com/Imhamza86/avenlo-android/actions/workflows/android-ci.yml)** — unit tests, debug APK build and lint.
- **[Follow Preview CI](https://github.com/Imhamza86/avenlo-android/actions/workflows/preview-ci.yml)** — browser JavaScript, PWA manifest and service-worker validation.
- **[Download the current debug APK](https://github.com/Imhamza86/avenlo-android/actions/runs/52001871485)** — run 25 artifact; temporary CI download, not a production release.
- **[Read product and engineering decisions](docs/)** — scope, architecture, quality gates and the [Quiet Instrument Today specification](docs/TODAY_QUIET_INSTRUMENT.md).

The browser companion is a functional prototype, not the Android binary. On Android Chrome, it can be added to the home screen and opened in a standalone window. It does not connect to the Android Room database. The native app remains the source of truth for Android behaviour.

## Current implementation

| Area | Current state |
|---|---|
| Native Android shell | Kotlin + Jetpack Compose + Material 3 |
| Daily tasks | Create, edit, complete and observe tasks |
| Persistence | Room / SQLite, local-first |
| Visual material | Quiet Instrument hierarchy with focused Haze glass surfaces |
| Browser companion | Quiet Instrument Today companion with browser-local persistence |
| Automated checks | Unit tests, debug APK build and Android lint workflow |
| Device verification | Not yet recorded |
| Public release | Not scheduled |

A green APK build is not a device test. Each milestone is reported separately as implemented, automated-tested, or device-verified.

## First end-to-end milestone

1. Create a task for today.
2. See it in the daily focus list.
3. Edit its title or detail.
4. Complete and reopen it.
5. Close and relaunch the Android process.
6. Confirm the Room record remains correct.

The browser companion makes the native Today interaction model inspectable from a phone. It intentionally exposes only the Today workflow; it is not used as evidence that Android persistence or platform behaviour works.

## Technology

| Concern | Choice | Why |
|---|---|---|
| Language | Kotlin | Native Android development |
| UI | Jetpack Compose + Material 3 | Declarative UI and platform semantics |
| Glass effects | Haze 2.2.0 | Source-backed blur, refraction and lighting |
| Persistence | Room / SQLite | Durable local source of truth |
| Async state | Coroutines, Flow, ViewModel | Lifecycle-aware data flow |
| Build | Gradle Kotlin DSL + version catalog | Reproducible dependency configuration |
| Automation | GitHub Actions | Repeatable verification and preview deployment |
| Browser companion | HTML, CSS and JavaScript | Direct mobile review without a native install |

Dependencies are pinned in the Gradle version catalog. Haze documentation: https://chrisbanes.github.io/haze/

## Repository map

- app/ — native Android application.
- docs/ — product specifications, architecture, design system and engineering policies.
- CONTRIBUTING.md / SECURITY.md / CHANGELOG.md — repository governance and project history.
- .github/ISSUE_TEMPLATE/ — structured bug and feature intake.
- docs/decisions/ — Architecture Decision Records (ADRs).
- .github/workflows/ — Android CI and GitHub Pages deployment.
- index.html — interactive browser companion.
- PREVIEW.md — how the browser companion behaves and what it does not prove.

## Engineering principles

1. **Correctness before breadth.** A small feature that survives real use is worth more than a large menu of placeholders.
2. **Local-first by default.** The first task workflow must work without an account or network.
3. **Material with a purpose.** Glass, blur, refraction and animation must clarify hierarchy and interaction, not obscure content.
4. **Accessible by construction.** Semantics, touch targets, contrast, text scaling and reduced motion are part of implementation.
5. **Measured performance.** Effects are profiled on representative hardware; visual quality does not excuse jank or excess battery use.
6. **Evidence-based status.** Code committed, CI passed, APK produced and physical-device tested are distinct claims.
7. **Document decisions, not theatre.** Documentation records real constraints, trade-offs, ownership and verification.

## Development

See the [Documentation Index](docs/README.md) for the full document map, the [Development Guide](docs/DEVELOPMENT.md) for engineering setup, and the [Physical Device Smoke Test](docs/DEVICE_TEST.md) for installing and reviewing a debug APK. See [Contributing](CONTRIBUTING.md) before opening a change.

The current CI runner provisions Gradle 9.6.0 and Android SDK API 37.1. The Android SDK platform is a preview channel dependency; re-evaluate it before any release and prefer the latest stable compile SDK that satisfies the pinned Compose toolchain. The repository does not yet claim a verified Gradle Wrapper or a physical-device build.

## Privacy

The first native milestone stores tasks on-device in Room. The browser companion stores its own sample workspace in browser local storage. Neither requires an account or sends task content to a project backend. See [Security and Privacy](SECURITY.md).

## Status and roadmap

The authoritative scope and milestone gates live in [Product Brief](docs/PRODUCT_BRIEF.md) and [Quality Strategy](docs/QUALITY_STRATEGY.md). Planned areas such as reminders, sync, accounts, AI assistance and iOS are not represented as shipped features.

---

<p align="center"><sub>Built carefully. Verified honestly. Improved continuously.</sub></p>
