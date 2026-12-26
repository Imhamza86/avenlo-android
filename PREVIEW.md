# Avenlo product preview

This repository-root page is an interactive browser prototype for reviewing the Avenlo visual direction and core task interactions. It is a companion to the native Android app, not the Android app itself.

## Try it
- Toggle tasks between open and complete.
- Add a task and category.
- Explore Today, Focus and Progress navigation states.
- Reset the demo and switch the page theme.

Prototype data lives in page memory only. Reloading resets it; no account or server is involved.

## GitHub Pages deployment
The preview is published from the repository root by the GitHub Actions workflow at `.github/workflows/deploy-pages.yml`. Every relevant push to `main` uploads the root site and deploys it to GitHub Pages.

In **Settings → Pages → Build and deployment**, set **Source** to **GitHub Actions** (not Deploy from a branch).

## Native app
The actual application remains Kotlin + Jetpack Compose. This prototype helps validate layout, hierarchy, copy and interaction. It does not prove Android persistence, accessibility, performance or platform behavior.
