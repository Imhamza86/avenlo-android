# ADR 0003: Maintain an interactive browser companion

- **Status:** Accepted
- **Date:** 2026-12-27
- **Decision:** Maintain a separate browser-based interaction prototype alongside the native Android implementation.

## Context

The primary reviewer needs to inspect and exercise the evolving product from an Android phone without requiring Android Studio or a locally installed APK. A static screenshot or device mock cannot validate task interaction.

## Decision

Publish a responsive browser companion through GitHub Pages. It implements the key interaction concepts and persists its own sample workspace in browser local storage.

The browser companion is explicitly separate from the native Android app:
- it does not execute Kotlin or Compose;
- it does not connect to Room;
- it does not prove native lifecycle, performance, accessibility or platform behaviour;
- it must not be presented as a native APK.

## Consequences

### Positive
- The product can be reviewed directly from a mobile browser.
- Interaction and visual decisions can be tested quickly.
- The preview can evolve alongside native implementation.

### Trade-offs
- Two implementations can drift.
- Browser rendering differs from Android Glass rendering.
- Local browser storage is not shared with the Android database.

## Operating rule

Every meaningful visual or interaction change should update the browser companion and the native implementation's design direction. The native app remains the product implementation; the browser companion is a review and iteration tool.
