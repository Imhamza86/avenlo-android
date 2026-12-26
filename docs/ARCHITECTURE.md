# Architecture

**Status:** Active implementation baseline  
**Scope:** First native Android milestone  
**Architecture style:** Single Android application module with feature-oriented packages  
**Last reviewed:** 2026-12-27

## 1. Constraints

- Android is the first and only native platform.
- The first workflow must operate offline.
- No account or remote backend is required.
- The project is developed and reviewed through GitHub and cloud CI; builds must be reproducible without relying on a developer's local machine state.
- The browser companion is a separate review surface and must not be confused with native runtime behaviour.

## 2. Runtime stack

| Layer | Implementation |
|---|---|
| UI | Jetpack Compose |
| Design primitives | Material 3 + Avenlo design tokens |
| Glass rendering | Haze 2.2.0 |
| Screen state | ViewModel + StateFlow |
| Async work | Kotlin Coroutines and Flow |
| Persistence | Room over SQLite |
| Build configuration | Gradle Kotlin DSL and version catalog |
| CI | GitHub Actions |

The Haze dependency is used for source-backed blur and refractive Glass. Its renderer may use a fallback on older devices or when platform capabilities are unavailable. Visual effects are not a correctness dependency.

## 3. Package boundaries

The current project remains one Gradle module. Packages are organized by responsibility rather than creating premature Gradle modules.

- app — Activity and application composition.
- data — Room entities, DAO, database and repository implementation.
- domain — task model and validation rules.
- feature.tasks — task ViewModel and task workflow coordination.
- ui — application shell, screens and dialogs.
- ui.components — reusable Avenlo surfaces and components.
- ui.theme — semantic colours and Material theme.

Do not add packages or abstractions solely for hypothetical future features.

## 4. Dependency direction

- Compose UI observes state and emits user intent.
- ViewModels coordinate UI actions and repository calls.
- Domain rules remain independent of Compose and Room.
- Repository interfaces describe the data operations required by the feature.
- Room entities and DAO queries remain persistence details.
- The repository maps persistence records into domain-facing task models.

No UI component should issue SQL or hold a direct database reference.

## 5. Task data lifecycle

1. The user submits a title and optional detail.
2. Domain validation normalizes the title and rejects invalid input.
3. The ViewModel invokes the repository in a coroutine.
4. The repository creates a Room entity with timestamps and planned date.
5. Room emits the updated query through Flow.
6. The ViewModel exposes observable state.
7. Compose recomposes from the new state.

Room is the native source of truth. UI-only optimistic state must not become a second durable task store.

## 6. Persistence model

The current task record contains a stable identifier, title, optional detail, planned date, completion state and timestamps. Keep the model small until a validated requirement needs more fields.

Rules:
- Store date-only planning values as ISO local dates where the feature is date-based.
- Store instants as epoch timestamps where an actual instant is required.
- Avoid storing formatted display strings.
- Do not add completion-history tables until history and undo requirements are clear.
- Never use destructive migration fallback in a release build.
- Test migrations when the schema changes.

## 7. Glass and rendering architecture

Haze is integrated at the reusable GlassSurface boundary. The screen provides a shared Haze source; foreground surfaces consume that source using HazeInput.Sources.

Design rules:
- Use Glass for distinct foreground layers such as cards, navigation and focused controls.
- Prefer Regular material for text-heavy panels; Clear is better suited to controls where the backdrop should remain visible.
- Do not place glass over a visually noisy background without checking text contrast.
- Do not rely on refraction or colour separation alone to communicate meaning.
- Respect reduced-motion and reduced-transparency preferences.
- Profile source capture, scrolling and recomposition on representative hardware.
- Keep a non-glass fallback for unsupported or degraded rendering paths.

Reference: https://chrisbanes.github.io/haze/

## 8. Time and scheduling

The first task workflow is date-based and does not promise notification delivery.

Before adding reminders, define:
- local date versus instant semantics;
- time-zone changes and daylight-saving transitions;
- missed reminder behaviour;
- reboot and app-update rescheduling;
- permission denial and revocation;
- Doze and battery restrictions;
- exact-alarm eligibility and policy;
- duplicate prevention and idempotency.

WorkManager is for deferrable work, not guaranteed wall-clock delivery. Exact alarms require a separate product and platform decision.

## 9. Network and backend

No backend is required for the first release.

If sync becomes a validated requirement, design authentication, authorization, row-level security, offline queues, conflict resolution, export, account deletion and threat models before selecting a service. A backend must solve a demonstrated product problem.

## 10. Security and privacy

- No secrets in source control.
- No sensitive task text in diagnostic logs.
- Request only permissions needed by an implemented feature.
- Review backup and device-transfer behaviour.
- Validate imported data before persistence.
- Document actual data flows before any public release.
- The browser companion uses browser local storage and is isolated from Room.

## 11. Build and delivery

Android CI currently provisions JDK 17, Gradle 9.6.0 and Android SDK API 37.1, then runs unit tests, assembles a debug APK and runs lint. API 37.1 is a preview SDK platform; it must be revisited before release.

The repository still needs a committed and validated Gradle Wrapper. CI success is not equivalent to physical-device verification.

## 12. Evolution policy

New modules, services and dependencies require a concrete need, an owner, a failure-mode review and an observable benefit. Keep the first app simple enough to understand end to end.
