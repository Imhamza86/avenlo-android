# Design System — Quiet Instrument

**Status:** Redesign implementation in review; visual and device acceptance pending  
**Scope:** Native Android and browser companion  
**Last reviewed:** 2026-12-28

## Identity boundary

Avenlo is a working product name. No final logo, monogram, app icon or brand identity has been approved. Do not treat the abstract orb PWA icon as a final brand asset.

## Colour tokens

| Token | Hex | Role |
|---|---|---|
| Ink | #0A0D14 | Primary mineral charcoal canvas |
| Mist | #F1F3FA | Primary text |
| Muted | #A0A9BB | Secondary text |
| Violet | #C3B4FF | Restrained primary accent and progress |
| Aqua | #9CE6DE | Secondary accent, completed state and ambient light |
| Glass Base | #171E2B | Raised dark fallback |
| Glass Raised | #202A3A | Focused dark fallback |

Use semantic tokens. Violet is a controlled signal, not a dominant wash. Aqua provides a secondary optical note and completed-state cue. Do not introduce an unrelated accent palette.

## Typography

System sans-serif on both platforms. Remote font downloads remain disabled until licensing, size, variable-font support and device rendering have been reviewed.

| Role | Native | Browser |
|---|---:|---:|
| Date | 11–12 sp | 11–12 px |
| Display title | 46 sp | 52–58 px |
| Section label | 10–11 sp | 10–11 px |
| Progress statement | 15–16 sp | 15–16 px |
| Task title | 15–16 sp | 15–16 px |
| Task detail | 12–13 sp | 12–13 px |
| Editor heading | 24–27 sp | 27 px |

## Geometry

- Base spacing: 4.
- Main inset: 24.
- Task row minimum height: 72.
- Touch target: at least 48.
- Editor top radius: 30.
- Floating control radius: 24.
- Progress trace: 2.
- Task separators: 1 dp/px hairline.

Task rows are not rounded cards. There is no large progress tile, website-style header/footer or placeholder navigation.

## Material hierarchy

1. **Canvas:** mineral charcoal with low-intensity violet and aqua ambient light.
2. **Content plane:** headings, progress and task rows remain unboxed.
3. **Clear glass control:** shallow blur, restrained tint and fine rim for the floating Add action.
4. **Regular glass editor:** stronger source-backed blur, controlled tint, edge response and specular highlight.
5. **Solid fallback:** opaque high-contrast dark surface.

Native uses Haze Glass. Browser uses CSS backdrop-filter. Their optical output may differ; preserve material roles, contrast and hierarchy.

## Interaction and accessibility

- Open/completed states differ by shape, line-through and text treatment, not colour alone.
- Every icon action has a semantic label.
- Minimum interactive targets remain 48 dp/px.
- Progress exposes range semantics.
- Editor focus is managed and background content is inert while open.
- Keyboard resizing updates available sheet height and focused-field scroll position.
- Reduced-motion and reduced-transparency browser fallbacks are included; native platform preference and device behaviour remain device-review items.

## Motion

- Task completion: 180 ms.
- Progress: 260 ms.
- Sheet: 220–280 ms.
- No perpetual ambient movement.
- Reduced motion removes non-essential transitions.

## Cross-platform contract

The native app remains the source of truth. The browser companion has independent localStorage and is not connected to Room. Both surfaces share semantic tokens, hierarchy, task grouping, editor intent and interaction states. Their optical rendering is allowed to differ by platform.
