# Changelog

Notable project changes are recorded here. This project is pre-release; entries describe repository changes, not public app releases.

## Unreleased

### Added
- Interactive browser companion with local task persistence, editing, completion, deletion, search, filters, planner view and basic insights.
- Installable browser app shell with manifest and service-worker caching.
- Haze 2.2.0 integration for native refractive glass surfaces.
- Repository contribution templates, Dependabot configuration and engineering documentation.

### Changed
- Reworked the browser companion from a static showcase into a responsive, app-like workspace.
- Added a standalone home-screen launch path for the browser companion.
- Removed the temporary A monogram from the native Today header.
- Added source-backed glass styling to native task surfaces and the floating action button.
- Removed unimplemented native navigation destinations so the first release exposes only working functionality.
- Added restrained size-change animation to reusable glass surfaces.

### Fixed
- Compose locale handling now observes the active platform locale rather than reading a non-observable default locale.

### Verification
- Android CI run 15 passed unit tests, debug APK assembly, Android lint and APK artifact upload for commit f0430db.
- Android CI run 17 passed unit tests, debug APK assembly, Android lint and APK artifact upload after the Haze navigation and glass-surface motion refinements.
- Android CI run 25 passed unit tests, debug APK assembly, Android lint and APK artifact upload for the focused Today-only native workflow.
- GitHub Pages deployment run 9 succeeded for the interactive browser companion and PWA assets.
- Preview CI run 1 passed inline JavaScript syntax, service-worker syntax and PWA manifest checks.
- Physical-device verification remains outstanding.
