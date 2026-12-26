# Security and Privacy

## Supported versions

Avenlo is in early development. There are no public production releases or supported release branches yet. Security fixes should target the current main branch.

## Reporting a vulnerability

Please do not publish exploitable details in a public issue. Use GitHub's private vulnerability reporting feature for this repository if it is enabled. Include:
- affected commit or file;
- impact and realistic attack conditions;
- reproduction steps or a proof of concept;
- suggested mitigation, if known.

Do not include real personal task content, credentials or private device data in a report.

## Current data boundaries

### Native Android application
- Task data is stored locally through Room / SQLite.
- No remote account or sync service is required for the first task workflow.
- Task content must not be written to diagnostic logs.
- Permissions should be requested only when a feature needs them.

### Browser companion
- Example tasks and user edits are stored in the current browser's localStorage.
- Browser data is not synchronized with the Android app.
- The preview does not send task content to a project backend.

## Before public release

A release review must cover Android backup behaviour, exported data, permissions, app signing, dependency vulnerabilities, privacy policy accuracy, data deletion and the Google Play Data safety declarations that apply to the actual shipped feature set.
