# ADR 0002: Use Haze for native glass rendering

- **Status:** Accepted for implementation; device performance validation pending
- **Date:** 2026-12-27
- **Decision:** Use Haze 2.2.0 for source-backed native blur and Glass surfaces.

## Context

Avenlo's intended visual language depends on real layered materials: visible backdrop, blur, tint, refraction, edge response and specular lighting. A translucent gradient alone does not deliver that material behaviour.

Compose's standard blur modifier blurs a composable's own content; it does not provide a reusable backdrop-glass material. A dedicated Compose library is justified for this product requirement.

## Decision

Integrate the Haze core and Glass artifacts, pinned to the same version (2.2.0). A shared Haze source is provided by the app background and consumed by reusable GlassSurface components.

Use Haze's built-in Regular style as the default for text-heavy surfaces. Tune tint, shape and lighting through a shared style. Keep the non-Haze translucent fallback for source-unavailable cases.

## Rationale

Haze 2.x exposes source-backed blur and a Glass material with refraction, depth blur, tint and specular lighting. Its Android support includes API 24+, with simplified fallback behaviour on some platform paths.

References:
- https://chrisbanes.github.io/haze/
- https://chrisbanes.github.io/haze/dev/effects/glass/

## Consequences

### Positive
- The native UI can render an actual glass material rather than approximating it with alpha and border alone.
- One reusable component centralizes visual consistency.
- The effect has documented fallback and performance controls.

### Trade-offs
- Blur and refraction can increase GPU and memory cost.
- Device and Android-version differences affect the rendered result.
- The implementation must preserve contrast when full effects are unavailable.
- CI success does not establish visual quality or frame-time performance.

## Validation required

- [ ] Confirm Haze 2.2.0 resolves and compiles with the pinned Kotlin, Compose and AGP toolchain.
- [ ] Run the complete CI workflow.
- [ ] Inspect actual rendering on a physical Android device.
- [ ] Measure scrolling and interaction performance on representative mid-range hardware.
- [ ] Verify reduced-transparency and reduced-motion behaviour.
