# Engineering Quality Strategy

This document defines the minimum quality gates for Avenlo. Passing a build is necessary, not sufficient.

## 1. Definition of done

A feature is not complete until:
- its user problem and acceptance criteria are documented;
- expected, empty, error and edge states are considered;
- domain behavior has automated tests;
- persistence behavior and migrations are tested where applicable;
- UI behavior is reviewed on small and large supported screens;
- accessibility semantics, text scaling, contrast and touch targets are checked;
- privacy and permission implications are reviewed;
- performance and battery implications are considered;
- documentation is updated;
- CI passes;
- a real-device smoke test is completed when device behavior matters.

## 2. Test layers

| Layer | Purpose | Examples |
|---|---|---|
| Unit | Fast deterministic business-rule checks | Validation, sorting, completion rules |
| Data/integration | Verify boundaries and persistence | DAO queries, repository behavior, migrations |
| UI | Verify user journeys | Create, edit, complete, recover |
| Accessibility | Verify inclusive interaction | Semantics, scalable text, contrast, focus |
| Performance | Catch regressions | Startup, scrolling, recomposition, database work |
| Device | Verify Android behavior | Notifications, reboot, lifecycle, permission flows |

Tests should assert behavior, not implementation trivia.

## 3. Critical edge cases

- Empty task list and first-run experience.
- Very long titles and descriptions.
- Rapid repeated taps and duplicate submissions.
- App process death during edits.
- Device restart and app update.
- Local date and time zone changes.
- Daylight-saving transitions where applicable.
- Notification permission denied or later revoked.
- Storage pressure and database failures.
- Large text and display scaling.
- Offline use and no network availability.
- Upgrade from every supported database schema version.

## 4. Accessibility baseline

- Meaningful labels and semantics for interactive controls.
- Screen-reader navigation in logical order.
- Text remains usable at large font scales.
- Contrast meets applicable WCAG guidance where practical.
- Touch targets meet Android accessibility guidance.
- Color is never the only way to communicate status.
- Motion can be reduced or avoided where system settings indicate sensitivity.

## 5. Privacy and security review

For every feature, ask:
- What data is collected or generated?
- Is it necessary?
- Where is it stored?
- Can it appear in logs, notifications, screenshots or backups?
- Does it leave the device?
- Which permission is required and why?
- Can the user inspect, export or delete it?
- What happens when an operation fails halfway through?

## 6. CI gates

The initial GitHub Actions pipeline should eventually run:
1. Gradle wrapper validation.
2. Static analysis and formatting checks.
3. Unit tests.
4. Debug build.
5. Additional instrumentation tests when a reliable emulator runner is configured.

Do not add a green badge or claim a passing pipeline until a real workflow has run successfully.

## 7. Release gates

Before any public release:
- test on supported Android versions and representative device sizes;
- verify app signing and artifact provenance;
- review current Google Play policies and declarations;
- complete privacy policy and data-safety work based on actual behavior;
- test install, upgrade, rollback/recovery and uninstall behavior;
- verify store screenshots and descriptions match the shipped product;
- resolve all known critical and high-severity defects.

## 8. Reporting standard

Every engineering update must distinguish:
- **Implemented:** code or configuration has been committed.
- **Automated-tested:** named checks ran and passed.
- **Device-verified:** behavior was tested on a physical device.
- **Not yet verified:** anything that has not been exercised.

Never infer device correctness from a successful cloud build.
