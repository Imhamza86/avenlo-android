# Avenlo Today — browser companion

**Live preview:** https://imhamza86.github.io/avenlo-android/  
**Design direction:** Quiet Instrument  
**Role:** Interactive mobile review companion  
**Native source of truth:** Kotlin + Jetpack Compose + Room  
**Hosting:** GitHub Pages

## Experience

The preview opens directly into Today. It is an application-like mobile surface, not a marketing page or desktop dashboard.

The new composition is built around:
- a quiet date anchor and single Today headline;
- a compact progress instrument without a dashboard card;
- a typographic task list with hairline separators;
- active tasks followed by a quieter completed group;
- one floating glass capture action;
- a focused lower-sheet editor.

Task rows are intentionally unboxed. Glass is reserved for the floating action and the editor, where it communicates depth and focus.

## Interactions

- Create a task with a required title and optional detail.
- Edit a task without changing completion state.
- Complete and reopen tasks.
- See progress and open-task count update.
- Dismiss the editor with its close action, backdrop or Escape.
- Validate blank titles and the 120-character limit.
- Preserve browser tasks after reload.
- Use focus management and keyboard-aware sheet sizing.
- Reset only the browser preview data with the small review control.

The preview retains the existing `avenlo.today.preview.v1` localStorage key and task schema so the visual reset does not discard browser-local work. Browser data is independent of Android Room and is not synchronized.

## Responsive behaviour

The app uses the phone viewport with safe-area insets and a 480 px maximum content width. It remains a constrained mobile experience on wider screens. The sheet responds to Visual Viewport resize/scroll events and moves focused fields into view when the on-screen keyboard changes available height.

The browser cannot control browser chrome or guarantee that a hosted test browser exposes an actual device keyboard. Keyboard-visible validation must be reported separately from simulated viewport resizing.

## Design language

Quiet Instrument uses mineral graphite, soft Mist text, cool supporting greys and a restrained violet and aqua accents. The task list is an unboxed typographic plane. The floating action uses shallow CSS glass; the editor uses a deeper translucent sheet with a fine top rim and controlled blur.

No remote fonts are loaded. Reduced-motion and reduced-transparency CSS fallbacks are included.

## Boundaries

- Browser state is local to the current browser profile.
- No synchronization with Room or a remote service is implemented.
- The preview does not prove native lifecycle, GPU performance, TalkBack behaviour or Android keyboard behaviour.
- Native and browser material output will differ because Compose/Haze and CSS use different renderers.

## Deployment and checks

GitHub Actions validates the mobile contract, accessible modal, task actions, localStorage, reduced-motion/transparency fallbacks, Visual Viewport handling, inline JavaScript, service worker and PWA manifest. GitHub Pages deploys the repository root from the default branch after the reviewed changes are merged.
