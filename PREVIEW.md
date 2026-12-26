# Interactive browser companion

**Live preview:** https://imhamza86.github.io/avenlo-android/  
**Role:** Product review surface for the Avenlo interaction and visual direction  
**Current version:** 0.3

## What you can do

- Add a task with title, detail, category and date.
- Edit an existing task.
- Complete or reopen a task.
- Delete a task.
- Search and filter today's tasks.
- Switch between Today, Planner, Insights and Library views.
- Review a seven-day planning strip and select a date.
- Review basic completion summaries.
- Reset the browser workspace to its example data.

## Persistence and privacy

The browser companion uses localStorage in the current browser profile. Data stays in that browser and is not synchronized with the native Android app, GitHub, or a remote service. Clearing site data or using a different browser/device will produce a separate workspace.

The first launch seeds clearly illustrative example tasks so the interface is immediately inspectable. Use **Reset demo** to restore those examples.

## What this preview does not prove

- It is not an APK and does not run Kotlin or Jetpack Compose.
- It does not use the Android Room database.
- It does not prove Android lifecycle, accessibility, performance, notifications or offline database behaviour.
- It does not establish that a future native screen is complete simply because a browser screen exists.

The native app and browser companion are developed in parallel against the same product intent. Differences must be documented and resolved as the native implementation grows.

## Deployment

The GitHub Actions workflow at .github/workflows/deploy-pages.yml publishes the repository-root static site to GitHub Pages. It runs on relevant pushes to main and can be manually dispatched from Actions.

GitHub Pages source must be set to **GitHub Actions** in repository settings.
