# Development Guide

## 1. Requirements

- JDK 17.
- Android Studio with Kotlin and Android SDK tooling.
- Android SDK API 37.1 for the currently configured CI baseline.
- Git.
- A physical Android device or emulator for platform verification.

The configured API 37.1 platform is a preview SDK. Before a release milestone, reassess whether the current stable SDK supports the pinned Compose toolchain. Do not change the compile SDK without running the complete CI workflow.

## 2. Repository setup

Clone the repository and open the root project in Android Studio. The repository currently uses Gradle 9.6.0 in CI. A committed Gradle Wrapper is still a required repository-hardening task; until then, use the IDE's configured Gradle installation or the same pinned Gradle version as CI.

## 3. Useful Gradle tasks

Run the equivalent tasks from the repository root once a validated wrapper is present:

- testDebugUnitTest — fast JVM unit tests.
- assembleDebug — produce a debug APK.
- lintDebug — Android static analysis.
- tasks — inspect the Gradle task graph.

CI currently provisions Gradle 9.6.0 and runs the first three tasks. The browser companion is plain static HTML/CSS/JavaScript and can be reviewed through GitHub Pages.

## 4. Dependency policy

- Declare versions in the Gradle version catalog.
- Prefer stable releases for production dependencies.
- Keep related artifacts on the same release line.
- Review transitive dependencies, licences, platform support and maintenance.
- Avoid adding libraries for a one-off visual flourish.
- Measure runtime cost before adopting effects broadly.

Haze is currently used for native glass. See https://chrisbanes.github.io/haze/ for API and performance guidance.

## 5. Change workflow

1. Identify the user-visible outcome.
2. Read the relevant product and architecture documents.
3. Make the smallest coherent implementation.
4. Add or update tests.
5. Run the relevant CI checks.
6. Review the browser companion if the visual direction changed.
7. Update documentation and decision records.
8. Report exactly what was implemented and verified.

## 6. Commit conventions

Use concise imperative messages with a scope when useful:
- feat(tasks): support editing task details
- fix(database): preserve completion state on update
- design(ui): refine glass navigation material
- docs(architecture): record persistence boundary

Avoid bundling unrelated refactors and feature changes in one commit.

## 7. Reporting

Every handoff must distinguish source changes, CI results, APK artifacts, browser deployment and physical-device verification. Never claim local device testing unless it actually occurred.
