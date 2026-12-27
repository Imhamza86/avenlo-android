# Avenlo Today — browser companion

**Live preview:** https://imhamza86.github.io/avenlo-android/  
**Role:** Mobile-first, interactive companion for reviewing the native Android Today experience  
**Native reference:** PR #11, `feature/today-task-composer`  
**Hosting:** GitHub Pages (repository-root static site)

## Experience

The preview opens directly into the Today workflow. It is intentionally not a marketing site or a dashboard. The current browser surface mirrors the native Today hierarchy:

- Localized current date and the Today heading.
- Daily completion summary and progress indicator.
- Quiet task rows with complete/reopen and edit actions.
- Empty, loading and storage-error states.
- A focused bottom-sheet task editor with title validation, a 120-character count, optional context, saving feedback and success/error messaging.
- A floating add-task action and keyboard-aware sheet sizing.

Planner, Insights, Library, date navigation, task deletion and unrelated exploratory controls are intentionally not exposed here. They are not part of the verified native Today milestone.

## Use it on a phone

Open the live preview in Android Chrome. The page uses the available viewport as an application surface, respects safe-area insets, and supports touch and keyboard interaction. The PWA manifest allows the browser's **Add to Home screen** flow where supported. Browser chrome remains under browser control.

On larger screens the app remains a constrained, centered mobile-width experience rather than expanding into a desktop dashboard.

## Interactions

- Add a task with a required title and optional detail.
- Edit a task without changing its completion state.
- Complete or reopen a task.
- See progress and remaining-task counts update immediately.
- Reset the browser preview data using the small reset action beneath the Today content.

Task titles are normalized like the native validator: leading/trailing whitespace is removed, repeated whitespace is collapsed, blank titles are rejected, and the maximum is 120 characters.

## Persistence and privacy

Browser tasks are stored under a preview-specific localStorage key in the current browser profile. They are independent of the Android Room database and are never synchronized with the Android application, GitHub or a remote service. If browser storage is unavailable, the preview explains that changes are session-only. Resetting preview data does not affect native Android data.

The initial browser workspace is empty, matching a fresh native installation. The preview does not seed illustrative tasks or claim that sample content is real user data.

## Visual relationship to Android

The native app remains authoritative. This companion follows the Android Today composition and Avenlo's current tokens: dark canvas, Mist text, Muted secondary text, Violet primary accent and Aqua secondary accent. Primary progress surfaces, clearer task rows and the focused editor use distinct material treatments.

Android uses Jetpack Compose and Haze source-backed glass. The browser uses CSS backdrop filters and layered translucent surfaces. Their exact blur, refraction, light response, font rasterization and motion cannot be pixel-identical across rendering engines.

## What this preview does not prove

- It is not an APK and does not run Kotlin, Compose or Room.
- It does not synchronize with native tasks.
- It does not prove Android lifecycle, database durability, TalkBack behaviour, GPU cost or physical-device performance.
- Browser-local storage can be cleared by the user or browser.
- The PWA shell can be cached, but a browser's first visit still requires a network connection.

## Deployment

GitHub Actions workflow `.github/workflows/deploy-pages.yml` publishes the repository root to GitHub Pages after relevant changes reach `main`. Preview CI validates the HTML contract, inline JavaScript syntax, service-worker syntax and PWA manifest.
