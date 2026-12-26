# Android UI Direction

**Status:** Active visual system, subject to device review  
**Platform:** Android phone first  
**Brand:** Placeholder wordmark only; no final logo approved  
**Last reviewed:** 2026-12-27

## 1. Design thesis

Avenlo should feel like a quiet, tactile workspace with a sense of depth. It should not look like a generic productivity dashboard, and it should not copy another platform's interface.

The glass aesthetic is a core material language, not a decorative filter. Backgrounds, foreground surfaces, navigation, dialogs and interactive controls should form a coherent hierarchy of translucent layers.

## 2. Visual world

- **Foundation:** deep mineral charcoal with subtle blue undertones.
- **Light:** restrained violet and aqua ambient light.
- **Material:** translucent glass with backdrop blur, refraction, edge definition and specular highlights where supported.
- **Typography:** highly legible sans-serif hierarchy with careful line lengths.
- **Shape:** generous continuous-feeling corners, but no excessive pill shapes.
- **Iconography:** one consistent outlined icon family.
- **Motion:** spring-like, brief and state-driven; never ornamental at the expense of responsiveness.

## 3. Material hierarchy

| Material | Use | Treatment |
|---|---|---|
| Canvas | Main app background | Dark mineral gradient and subtle ambient light |
| Primary glass | Main focus panels | Regular blur, controlled tint, readable content |
| Secondary glass | Supporting cards and navigation | Lighter depth, thinner edge and restrained highlight |
| Clear glass | Compact controls over visual content | Shallower blur, more visible backdrop |
| Solid fallback | Reduced transparency / unsupported rendering | Opaque, high-contrast surface |

Do not put the same glass treatment on every component. A strong surface hierarchy requires some elements to remain quiet and flat.

## 4. Optical rules

The native app uses Haze as its glass rendering engine:
- source-backed blur and refraction are driven by an explicit Haze source;
- Regular material is the default for text-heavy surfaces;
- Clear material is reserved for controls that benefit from visible backdrop detail;
- rim lighting and edge definition must remain subtle;
- chromatic aberration is off unless a measured design need justifies it;
- fallback rendering must preserve contrast and hierarchy.

The browser companion uses CSS backdrop-filter and its own fallback. It is a design and interaction review surface, not a pixel-identical renderer.

## 5. Layout contract

The Today screen answers:
1. What day is this?
2. What matters today?
3. What remains?

The first viewport contains:
- date context and a concise human headline;
- a useful daily progress summary;
- a focus list with clear open/completed states;
- a fast capture action.

The first native slice intentionally omits destination navigation until Planner, Insights and Library have real workflows. When multiple destinations are implemented, compact widths will use bottom navigation and expanded widths may use a navigation rail. Primary touch targets meet Android guidance.

## 6. Interaction and motion

- Task completion has an immediate, restrained visual response.
- Adding or editing uses a focused sheet/dialog with validation.
- Navigation transitions should preserve context.
- Motion communicates a state change or spatial relationship.
- Reduced-motion preferences disable non-essential animation.
- Haptics, if introduced, must be subtle and configurable.
- No critical action depends on hover.

## 7. Brand restraint

The current avenlo text is a temporary working-name treatment. Do not invent a permanent monogram, symbol or final brand mark. Brand exploration is a separate design milestone and must include small-size, monochrome, accessibility and long-term usage tests.

## 8. Device quality

Visual review must include a mid-range Android device. The design must not depend on the most expensive GPU or the newest system blur APIs. When effects degrade, the app should remain beautiful, readable and fast.

## 9. Acceptance checklist

- [ ] Glass reads as a material, not a translucent flat card.
- [ ] Backdrop content is visible but does not compete with text.
- [ ] Edges and highlights are visible against both bright and dark backdrops.
- [ ] Surface hierarchy is consistent across screens.
- [ ] Task rows remain easy to scan.
- [ ] Motion is brief and meaningful.
- [ ] Reduced-motion and reduced-transparency fallbacks are readable.
- [ ] Performance is measured on target hardware.
