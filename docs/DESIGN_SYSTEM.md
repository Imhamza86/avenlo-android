# Design System — Quiet Instrument

**Status:** Implemented in redesign branch; visual and device acceptance pending  
**Scope:** Native Android and browser companion  
**Last reviewed:** 2026-12-28

## Identity boundary

Avenlo is a working product name. No final logo, monogram, app icon or brand identity has been approved. The visual system is a product interface direction, not a final brand package.

## Semantic colour

| Token | Hex | Role |
|---|---|---|
| Ink | #0B1011 | Primary canvas |
| Canvas raised | #111918 | Background depth |
| Mist | #E8EBE4 | Primary text |
| Muted | #A2ACA7 | Secondary text |
| Quiet | #71807A | Supporting labels |
| Accent | #A8C9B8 | Primary action and completion |
| Accent soft | #B7A9CE | Secondary optical highlight |
| Glass base | #151D1C | Opaque material fallback |
| Glass raised | #202A27 | Focused fallback |
| Hairline | rgba(232,235,228,0.13) | Task separation |

Do not use the previous violet-led palette as the default. Jade is the primary signal; the soft iris note is secondary and sparing.

## Typography

System sans-serif on both platforms. No remote font downloads.

| Role | Native | Browser |
|---|---:|---:|
| Date | 11–12 sp | 11–12 px |
| Display title | 46 sp | 52–58 px |
| Section label | 10–11 sp | 10–11 px |
| Progress statement | 15–16 sp | 15–16 px |
| Task title | 15–16 sp | 15–16 px |
| Task detail | 12–13 sp | 12–13 px |
| Editor heading | 24–27 sp | 27 px |

Use medium weights and controlled negative tracking for display text. Do not sacrifice large-text support for tight line-height.

## Geometry

- Base spacing: 4.
- Main inset: 24.
- Task row minimum height: 72.
- Touch target: at least 48.
- Editor top radius: 30.
- Floating control radius: 24.
- Progress trace: 2.
- Task separators: 1 px/dp hairline.

No rounded task cards. No large progress tile. No website-style header/footer or secondary navigation.

## Material hierarchy

1. Canvas: dark mineral base, low-energy directional light.
2. Content plane: headings, progress and task rows remain unboxed.
3. Floating action: shallow clear glass, restrained rim and blur.
4. Editor: deeper regular glass with source-aware backdrop, top-edge reflection and stronger elevation.
5. Fallback: solid dark material with readable contrast.

Native uses Haze Glass. Browser uses CSS backdrop-filter and layered tint. Do not force identical blur values across renderers; preserve role, contrast and depth.

## Interaction and accessibility

- Open/completed states differ by shape, line-through and text emphasis, not colour alone.
- Every icon action has a semantic label.
- Minimum interactive targets remain 48 dp/px.
- Progress exposes range semantics.
- Editor focus is managed and background content is inert while open.
- Keyboard resizing updates the available sheet height and focused-field scroll position.
- Reduced-motion and reduced-transparency styles are included in the browser; native fallback and device verification remain explicit review items.

## Motion

- Task completion: 180 ms.
- Progress: 260 ms.
- Sheet: 220–280 ms.
- No perpetual ambient movement.
- Reduced motion removes non-essential transitions.

## Cross-platform contract

The native app remains the source of truth. The browser companion has independent localStorage and is not connected to Room. Both surfaces share the same semantic tokens, hierarchy, task grouping, editor intent and interaction states. Their optical rendering is allowed to differ by platform.
