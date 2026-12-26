# Changelog

Notable project changes are recorded here. This project is pre-release; entries describe repository changes, not public app releases.

## Unreleased

### Added
- Interactive browser companion with local task persistence, editing, completion, deletion, search, filters, planner view and basic insights.
- Haze 2.2.0 integration for native refractive glass surfaces.
- Product, architecture, quality, design and development documentation.

### Changed
- Reworked the browser companion from a static showcase into a usable workspace.
- Removed the temporary A monogram from the native Today header.
- Improved native glass surface hierarchy and colour tokens.

### Fixed
- Compose locale handling now observes the active platform locale rather than reading a non-observable default locale.

### Verification
- Earlier CI evidence: unit tests and debug APK assembly passed.
- Earlier CI evidence: Android lint failed on the locale issue; a fix is committed and awaits a fresh complete workflow run.
- Physical-device verification remains outstanding.
