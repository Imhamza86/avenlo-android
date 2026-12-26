# ADR 0001: Android-first, local-first application

- **Status:** Accepted as the initial direction
- **Date:** 2026-12-26
- **Decision owners:** Product owner and engineering agent

## Context

The product needs a dependable first implementation that can be developed and tested with the available Android-first workflow. Introducing multiple clients, accounts or cloud infrastructure before validating the core experience would add cost and complexity without proving user value.

## Decision

1. Build Android first using Kotlin and Jetpack Compose.
2. Use Room/SQLite as the initial source of truth.
3. Do not require account creation or a remote backend in the first release.
4. Use Coroutines and Flow for asynchronous and observable application state.
5. Use WorkManager for deferrable background work; use exact alarms only if justified by a specific requirement and current platform rules.
6. Keep boundaries clear enough to support later sync, but do not build speculative sync infrastructure.
7. Consider a separate native Swift/SwiftUI iOS client only after the Android product is validated.

## Consequences

### Positive
- One platform and one primary user journey to validate.
- Offline operation and reduced data exposure by default.
- Fewer services, credentials and operational failure modes.
- Easier testing of persistence and core behavior.

### Trade-offs
- iOS is not delivered by the initial codebase.
- Future sync will require explicit conflict, identity and privacy design.
- Android background execution and notification behavior remain subject to OS restrictions.

## Revisit when

- A validated user need requires cloud backup or multi-device sync.
- iOS becomes a funded and prioritized product requirement.
- A platform limitation materially blocks a core experience.
