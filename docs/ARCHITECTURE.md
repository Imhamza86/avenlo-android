# Architecture Baseline

**Status:** Proposed architecture; implementation details will be validated against current Android guidance and pinned dependencies.

## 1. Architectural goals

- Local-first operation with no required network connection.
- Clear separation between UI, domain rules and data access.
- Testable business logic.
- Predictable lifecycle and background behavior.
- Small dependency surface and explicit permissions.
- Future extension points for optional sync without making the first release depend on a backend.

## 2. Technology direction

- Kotlin for application code.
- Jetpack Compose for declarative UI.
- Material 3 as a foundation, with Avenlo-owned tokens and components.
- Room over SQLite for structured local persistence.
- Kotlin Coroutines and Flow for asynchronous work and observable state.
- WorkManager for deferrable, constraint-aware background work.
- AlarmManager only if a validated user requirement needs time-critical behavior and current Android policy permits it.
- Gradle Kotlin DSL, Gradle Wrapper and version catalog.
- GitHub Actions for repeatable build and test automation.

Exact library and SDK versions are intentionally not frozen in this planning document. They must be checked against official release notes and compatibility matrices when the Android project is generated.

## 3. Proposed module structure

Start with a single application module unless code ownership or build performance gives a concrete reason to split it.

Within the app, keep package boundaries explicit:

```text
app/
  src/main/
    java/.../avenlo/
      app/          # Application class and app-level wiring
      navigation/  # Navigation graph and destinations
      core/
        design/    # Theme, tokens and reusable UI components
        model/     # Shared value types only when justified
        database/  # Room database, entities and DAOs
      feature/
        home/      # Daily overview
        tasks/     # Task capture, edit and completion
      domain/      # Use cases and business rules
      data/        # Repository implementations and mappings
```

Avoid creating empty abstractions for hypothetical future features. Extract modules when there is a measurable reason.

## 4. Dependency direction

- UI depends on domain-facing state and actions.
- Domain rules do not depend on Android UI classes or Room.
- Data implementations satisfy repository contracts.
- Room entities remain persistence details; map them to domain models where that separation adds value.
- Android framework APIs stay at platform boundaries.

## 5. State and UI

- Compose screens render immutable UI state.
- User intent is sent through explicit events/actions.
- ViewModels coordinate screen state and call domain/data interfaces.
- Coroutines are scoped to lifecycle-aware owners.
- Flow is used for observable local data where it improves correctness.
- UI state must represent loading, empty, content and recoverable error conditions.

## 6. Persistence

Room is the source of truth for the first release.

Initial data modeling should remain small. Candidate concepts:
- Task: stable ID, title, optional description, status, created/updated timestamps, optional planned date/time, ordering metadata.
- Completion history: only if product research shows that event history is needed; do not duplicate state without a clear purpose.

Schema migrations must be tested. Avoid destructive migration fallbacks in release builds.

## 7. Time and reminders

Time-based behavior is a correctness and trust boundary.

Before implementation, define:
- whether stored values represent an instant, local date, or local wall-clock time;
- behavior when the device time zone changes;
- daylight-saving transitions;
- reboot and app-update rescheduling;
- permission denial and exact-alarm eligibility;
- Doze and battery restrictions;
- duplicate prevention and idempotency;
- missed or late reminder semantics;
- notification privacy and lock-screen content.

WorkManager is for deferrable work, not a guarantee of exact wall-clock delivery. Android may delay work due to system constraints. Exact alarms require separate justification and policy review.

## 8. Networking and backend

No remote backend is required for the first release.

If account-based sync becomes a validated requirement, evaluate a backend such as Supabase with:
- explicit authentication and authorization design;
- row-level security policies;
- conflict resolution and offline queue semantics;
- data export and account deletion flows;
- threat modeling and privacy review.

Do not add a backend merely to make the architecture appear scalable.

## 9. Security and privacy boundaries

- No secrets committed to the repository.
- No sensitive task text in logs, analytics or crash breadcrumbs.
- Request only runtime permissions that support a clear user-facing feature.
- Review Android backup and device-transfer behavior.
- Validate exported/imported data before use.
- Use secure storage only if a genuine secret or credential is introduced.
- Document data collection accurately before any store submission.

## 10. Build and delivery

- Commit the Gradle Wrapper and version catalog.
- Pin dependency versions and review updates deliberately.
- CI should run formatting/lint, unit tests and debug compilation.
- Release signing material must never be committed.
- CI secrets belong in GitHub Actions secrets or a suitable secret manager, never source files.
- Produce installable artifacts only after the build pipeline is verified.

## 11. Future evolution

Potential later capabilities include sync, iOS, widgets and integrations. Each requires a separate product decision and architecture review. The initial Android codebase should remain straightforward rather than carrying speculative abstractions.
