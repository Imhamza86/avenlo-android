# Design System

**Status:** Initial token set; ongoing implementation  
**Scope:** Native Android and browser companion  
**Last reviewed:** 2026-12-27

## 1. Identity boundary

Avenlo is a working product name. No final logo, monogram, app icon or brand identity has been approved. The browser companion's abstract orb is a temporary PWA install icon only. Do not use it as a final brand asset.

## 2. Colour tokens

| Token | Hex | Role |
|---|---|---|
| Ink | #0A0D14 | Primary dark canvas |
| Mist | #F1F3FA | Primary text |
| Muted | #A0A9BB | Secondary text |
| Violet | #C3B4FF | Primary accent and progress |
| Aqua | #9CE6DE | Secondary accent and ambient light |
| Glass Base | #171E2B | Raised dark material base |
| Glass Raised | #202A3A | Secondary raised surface |

Use semantic tokens in components. Avoid hardcoding one-off accent colours in screens.

## 3. Material tokens

| Material | Native implementation | Intended role |
|---|---|---|
| Canvas | Dark gradient and ambient light | Establish depth |
| Regular Glass | Haze Regular | Text-heavy panels and cards |
| Clear Glass | Haze Clear | Controls where backdrop detail should remain visible |
| Fallback surface | Translucent gradient with edge | When source-backed rendering is unavailable |
| Solid surface | Material 3 surface token | Dialogs or high-contrast contexts where translucency is inappropriate |

The current reusable native GlassSurface uses Haze Regular with a controlled white tint, 26 dp rounded corners, restrained specular response and a non-Haze fallback.

## 4. Shape and spacing

- Use a 4 dp base spacing rhythm.
- Keep task rows compact but comfortable to scan.
- Use generous corners for primary glass panels.
- Reserve capsule shapes for small metadata and status, not every control.
- Preserve 48 dp minimum interactive targets.
- Keep content padding responsive rather than hardcoding device-specific widths.

Current implementation uses 26 dp glass panels and 20 dp primary action corners. These are starting tokens, not a frozen visual specification.

## 5. Typography

The native application currently uses Material 3 typography with system sans-serif fallback. The browser companion uses DM Sans for interface text and Manrope for display hierarchy through Google Fonts.

A native custom font decision is deferred until font licensing, download size, variable-font support and device rendering have been reviewed. Text hierarchy and accessibility take priority over a particular typeface.

## 6. Iconography

Use one consistent outlined icon family with clear semantic labels. Avoid emoji and Unicode glyphs as interface icons. Every icon-only action needs a content description and an accessible target.

## 7. Motion

Motion should explain state, not decorate empty space.

- Task completion: quick state transition.
- Surface size changes: spring-like, low-amplitude movement.
- Dialogs: clear entry and exit with no long delay.
- Navigation: preserve context and avoid disorienting motion.
- Reduced motion: disable non-essential movement.

The native glass component currently animates size changes. Broader motion specifications remain to be implemented and device-reviewed.

## 8. Accessibility and fallback

- Text must remain readable over the captured backdrop.
- Glass must not be the only signal of state.
- Respect reduced-transparency and reduced-motion settings.
- Use opaque, high-contrast fallback surfaces when required.
- Avoid excessive chromatic aberration and large blur radii.
- Profile on mid-range Android hardware before increasing glass coverage.

## 9. Cross-surface consistency

The browser companion uses CSS backdrop-filter and browser animation APIs. The native app uses Haze and Compose. Their exact optical output will differ by platform; maintain consistent hierarchy, colour intent, spacing and interaction semantics rather than forcing pixel parity.
