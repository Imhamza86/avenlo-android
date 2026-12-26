# Avenlo product preview

This repository-root page is an interactive browser prototype for reviewing the Avenlo visual direction and core task interactions. It is a companion to the native Android app, not the Android app itself.

## Try it
- Toggle tasks between open and complete.
- Add a task and category.
- Explore Today, Focus and Progress navigation states.
- Reset the demo and switch the page theme.

Prototype data lives in page memory only. Reloading resets it; no account or server is involved.

## GitHub Pages
Configure Pages to use **Deploy from a branch**, branch **main**, folder **/ (root)**. The page is plain HTML/CSS/JavaScript and needs no build step. Commits to main publish automatically.

## Native app
The actual application remains Kotlin + Jetpack Compose. This prototype helps validate layout, hierarchy, copy and interaction. It does not prove Android persistence, accessibility, performance or platform behavior.