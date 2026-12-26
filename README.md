# Avenlo for Android

<p align="center">
  <strong>A calmer, more intentional way to make progress.</strong>
</p>

<p align="center">
  <em>Make every day count.</em>
</p>

---

> **Project status:** Early product discovery and engineering foundation  
> **Platform:** Android first  
> **Application ID:** Not yet assigned  
> **Product name:** Avenlo (working brand; trademark, domain and store-name clearance pending)

Avenlo is being developed as a thoughtful personal study and productivity companion. The first release is focused on helping one person plan meaningful work, follow through on it, and understand their progress without turning productivity into another source of pressure.

The product will begin as a local-first Android application. No account, cloud sync, advertising SDK, or analytics service is required for the initial release.

## Product principles

- **Useful before impressive.** Every feature must solve a real user problem.
- **Calm by default.** Clear hierarchy, restrained motion and low-friction interactions.
- **Local-first.** Personal data stays on-device in the initial release.
- **Reliable over clever.** Scheduling, persistence and recovery deserve rigorous testing.
- **Accessible by design.** Dynamic type, contrast, touch targets and assistive technology are first-class requirements.
- **Honest progress.** No fabricated metrics, streak pressure or manipulative engagement loops.

## Planned technology

| Area | Direction |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 foundation with a custom design system |
| Persistence | Room / SQLite |
| Async work | Kotlin Coroutines + Flow |
| Background work | WorkManager; exact alarms only when justified |
| Build | Gradle Kotlin DSL, wrapper and version catalog |
| Quality | Unit, integration, UI, accessibility and performance tests |
| CI | GitHub Actions |

Dependency versions and Android SDK targets will be selected from current official documentation when implementation begins, then pinned and reviewed.

## Repository map

```text
.
├── README.md
├── docs/
│   ├── PRODUCT_BRIEF.md
│   ├── ARCHITECTURE.md
│   ├── QUALITY_STRATEGY.md
│   └── decisions/
│       └── 0001-android-first-local-first.md
└── .github/
    └── (workflow and contribution templates to follow)
```

## Live product preview

A browser-based prototype is available through [Avenlo Preview](https://imhamza86.github.io/avenlo-android/). It is a review surface for the visual direction and early interactions; the native Android application is developed separately. See [PREVIEW.md](PREVIEW.md) for details.

## Development status

This repository currently contains the product and engineering foundation. No production application code or runnable APK is claimed yet.

The implementation sequence will be:

1. Validate product scope and core user journeys.
2. Establish the Android project, build configuration and CI.
3. Implement the design system and navigation shell.
4. Build the first end-to-end user workflow with local persistence.
5. Add reminders only after scheduling semantics and platform constraints are designed.
6. Expand through tested, documented increments.

## Privacy and security

The initial product is designed to work without an account or remote backend. Sensitive data should not be logged. Database migrations, backup behavior, exported data and notification content will receive explicit privacy review before release.

See [Product Brief](docs/PRODUCT_BRIEF.md), [Architecture](docs/ARCHITECTURE.md), [Quality Strategy](docs/QUALITY_STRATEGY.md) and [Architecture Decision Record 0001](docs/decisions/0001-android-first-local-first.md).

## Naming notice

Avenlo is a working product name, not a representation of trademark availability or legal clearance. Public branding and store publication are gated on appropriate name, domain and trademark checks.

---

Built deliberately. Improved continuously.
