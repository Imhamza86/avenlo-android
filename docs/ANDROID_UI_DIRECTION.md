# Android UI Direction — Quiet Instrument

**Status:** Redesign implementation in review; actual Android rendering pending  
**Platform:** Android phone first  
**Brand:** Original Avenlo placeholder wordmark only; no final logo approved  
**Last reviewed:** 2026-12-28

## Design thesis

Avenlo is a quiet, tactile workspace for deciding what matters today, capturing it quickly and returning to it without guilt or friction. The Today screen must not resemble a generic productivity dashboard or copy another platform's interface.

The glass aesthetic is a material language, not a decorative filter. Depth, backdrop response, refraction-inspired treatment, edge definition and specular highlights must clarify spatial hierarchy without reducing readability.

## Confirmed original visual world

- **Foundation:** deep mineral charcoal with subtle blue undertones.
- **Light:** restrained violet and aqua ambient light.
- **Material:** translucent glass with backdrop blur, refraction, edge definition and specular highlights where supported.
- **Typography:** highly legible sans-serif hierarchy with careful line lengths.
- **Shape:** generous continuous-feeling corners, but no excessive pill shapes.
- **Iconography:** one consistent outlined icon family.
- **Motion:** brief, spring-like and state-driven; never ornamental at the expense of responsiveness.

The original colour intent remains. The redesign deliberately reduces the amount of violet on screen rather than replacing Avenlo's palette with an unapproved new accent.

## New Today composition

The first viewport answers:
1. What day is this?
2. What matters today?
3. What remains?

The screen is composed as one continuous content plane:
- a small date context and a single “Today” display headline;
- a compact daily progress statement and thin progress trace;
- an unboxed focus list with clear open/completed states;
- a fast capture action.

Open tasks lead. Completed tasks remain in context in a quieter group. Task rows use typography, touch targets and hairline separators—not individual glass cards. The first slice still omits Planner, Insights and Library navigation until those destinations have real workflows.

## Material hierarchy

| Material | Use | Treatment |
|---|---|---|
| Canvas | Main app background | Deep mineral charcoal with subtle violet/aqua ambient light |
| Content plane | Date, progress, task list | Flat, calm, readable; no card container |
| Focused glass | Task editor | Haze Regular / deeper CSS glass, controlled tint, refraction-inspired depth and fine specular rim |
| Clear glass | Add task control | Haze Clear / shallow CSS glass, visible backdrop and restrained edge |
| Solid fallback | Reduced transparency / unsupported rendering | Opaque, high-contrast surface |

Do not apply the same treatment everywhere. The task list intentionally stays quiet and flat. Glass is concentrated where a surface changes focus or floats above content.

## Optical rules

The native app uses Haze:
- source-backed blur and refraction use an explicit Haze source;
- Regular material is used for the text-heavy editor;
- Clear material is reserved for the compact floating control;
- rim lighting and edge definition stay subtle;
- chromatic aberration remains off unless a measured design need justifies it;
- fallback rendering preserves contrast and hierarchy.

The browser companion uses CSS backdrop-filter and a separate fallback. It is a design and interaction review surface, not a pixel-identical renderer.

## Palette and colour restraint

| Token | Value | Role |
|---|---|---|
| Ink | #0A0D14 | Mineral charcoal canvas |
| Mist | #F1F3FA | Primary text |
| Muted | #A0A9BB | Secondary text |
| Violet | #C3B4FF | Restrained primary accent and progress |
| Aqua | #9CE6DE | Secondary accent, completed state and ambient light |
| Glass Base | #171E2B | Raised fallback |
| Glass Raised | #202A3A | Focused fallback |

Violet should appear as a precise signal, not a screen-wide wash. Aqua supports completion and ambient light. Avoid extra neon, random gradients and permanent glowing decorations.

## Typography and geometry

Use a legible system sans-serif until a custom font decision has been reviewed for licensing, size and native rendering.

- Date: 11–12 sp/px, medium, tracked.
- Display title: 46 sp native / 52–58 px browser.
- Section label: 10–11 sp/px, tracked.
- Progress statement: 15–16 sp/px.
- Task title: 15–16 sp/px.
- Task detail: 12–13 sp/px.
- Editor title: 24–27 sp/px.

Use a 4 dp/px spacing rhythm, 24 dp/px horizontal inset, 72 dp/px minimum task rows and at least 48 dp/px touch targets. The editor uses a generous top radius; pills are not the default geometry.

## Task states

- **Open:** full-contrast title, optional detail and quiet outlined completion ring.
- **Completed:** same position and context, line-through and filled aqua check; keep text readable.
- **Empty:** no card. A small ambient marker, one concise sentence and a direct invitation to capture a task.
- **Loading:** compact progress indicator in the content plane.
- **Error:** plain text and retry action, no decorative error card.

## Editor

The editor is a focused lower sheet with CAPTURE/REFINE context, a clear title, required title field, optional detail, character count, inline validation and one primary action. Fields use a restrained underline treatment. The sheet must scroll when the keyboard reduces available height and keep the save action reachable.

## Motion

- Completion/check response: about 180 ms.
- Progress trace: about 260 ms.
- Editor entry/exit: about 220–280 ms.
- No continuous ambient animation.
- Reduced-motion preferences disable non-essential animation.

## Device quality and acceptance

- [ ] Glass reads as a material, not a translucent flat card.
- [ ] Backdrop remains visible without competing with text.
- [ ] Task rows remain easy to scan.
- [ ] Motion is brief and meaningful.
- [ ] Reduced-motion and reduced-transparency fallbacks are readable.
- [ ] Performance is measured on representative mid-range Android hardware.
- [ ] Native screenshot states are captured on an emulator or physical device.
