# Quality Strategy

**Policy:** A feature is not done because it renders or compiles.  
**Applies to:** Native Android app, browser companion, CI and documentation  
**Last reviewed:** 2026-12-27

## 1. Definition of done

A change is complete only when:
- the user problem and acceptance criteria are clear;
- loading, empty, populated, validation and recoverable-error states are considered;
- domain behaviour has automated tests;
- persistence and migrations are tested where relevant;
- accessibility semantics and touch targets are checked;
- contrast and text scaling are reviewed;
- motion and transparency fallbacks are considered;
- performance and battery impact are understood;
- privacy and permission implications are documented;
- relevant docs and the browser companion are updated;
- required CI checks pass;
- physical-device verification is recorded when platform behaviour matters.

## 2. Verification vocabulary

| Term | Evidence required |
|---|---|
| Implemented | Change exists in the repository |
| Unit-tested | Named unit tests ran and passed |
| Integration-tested | Data/persistence boundary tests ran and passed |
| Build-verified | Debug or release build completed successfully |
| Lint-verified | Android lint completed with no errors |
| Browser-reviewed | Current deployed preview was opened and its key interactions exercised |
| Device-verified | App installed and exercised on a physical Android device |
| Release-ready | All release gates, policy checks and signing controls passed |

Never substitute one status for another.

## 3. Test layers

| Layer | What it proves | Minimum examples |
|---|---|---|
| Domain unit | Business rules | Blank, long and normalized task titles |
| DAO / Room | Query and persistence semantics | Insert, observe, update, completion, date filtering |
| Repository | Mapping and orchestration | Correct date and state mapping |
| ViewModel | User action and state flow | Create, edit, toggle, error handling |
| Compose UI | User journey and semantics | Add, edit, complete, empty state |
| Browser | Companion interaction | CRUD, navigation, browser persistence, reset |
| Device | Android platform behaviour | Install, relaunch, lifecycle, system bars, blur fallback |

Tests should assert externally meaningful behaviour, not private implementation details.

## 4. Critical edge cases

- Empty task list and first-run experience.
- Blank, whitespace-only and maximum-length titles.
- Optional detail with whitespace.
- Rapid repeated submission.
- Task edit while the list updates.
- Process death during a write.
- App restart and database recovery.
- Local date and time-zone change.
- Storage pressure and database errors.
- Large font and display scaling.
- Screen-reader navigation.
- Offline operation.
- Low-memory and low-GPU conditions.
- Reduced motion and reduced transparency.
- Haze fallback when hardware blur or refraction is unavailable.

## 5. Accessibility baseline

- Every actionable icon has a meaningful accessible label.
- Interactive targets are at least 48 dp where Android guidance applies.
- Focus and screen-reader order match visual order.
- Text remains usable at large font scales.
- Status is not communicated by colour alone.
- Motion is non-essential and can be reduced.
- Glass surfaces preserve sufficient contrast over all supported backgrounds.
- Reduced-transparency settings have a readable fallback.

## 6. Visual and motion review

Review at minimum:
- compact Android width;
- larger phone width;
- light and dark appearance when both are supported;
- large text;
- reduced motion;
- high-contrast or reduced-transparency conditions;
- slow device / low-memory conditions.

Blur and refraction are expensive effects. Profile a release-like build on representative devices before increasing the number or radius of surfaces.

## 7. CI gates

The Android workflow runs:
1. JDK and Android SDK setup.
2. Unit tests.
3. Debug APK assembly.
4. Android lint.
5. APK artifact upload.

A successful workflow requires all required steps to pass. Do not create green status badges manually or hide lint failures behind an unreviewed baseline.

## 8. Release gates

Before public distribution:
- stable SDK and dependency compatibility are confirmed;
- Gradle Wrapper is committed and validated;
- supported Android versions are tested;
- device smoke tests pass;
- app signing is configured outside source control;
- privacy policy and Play declarations reflect actual behaviour;
- install, upgrade, backup, restore and uninstall behaviour are reviewed;
- store media and descriptions match the shipped product;
- critical and high-severity defects are resolved.

## 9. Failure reporting

Every engineering update must include:
- what changed;
- commit or workflow evidence;
- what passed;
- what failed;
- what remains unverified;
- whether user action is required.

Do not claim that an APK was tested on a phone because CI produced it.
