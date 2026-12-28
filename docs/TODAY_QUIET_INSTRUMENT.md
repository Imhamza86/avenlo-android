# Avenlo Today — Quiet Instrument implementation specification

This shared implementation contract ties the native Today screen and browser companion to Avenlo's original visual identity while removing the rejected card-dashboard composition.

## Confirmed product and visual requirements

- Quiet, tactile workspace; calm over pressure.
- Deep mineral charcoal with subtle blue undertones.
- Restrained violet and aqua ambient light.
- Real source-backed native glass using Haze, with a separate CSS browser implementation.
- Material hierarchy rather than a universal transparent-card treatment.
- Readable task rows, accessible touch targets and brief state-led motion.
- Today remains the only application scope in this milestone.

## Layout sequence

1. Date context and one “Today” headline.
2. Compact progress statement and 2 dp/px progress trace.
3. “IN FOCUS” label and open count.
4. Unboxed open-task rows with fine separators.
5. Optional completed group after open tasks.
6. Empty/loading/error states in the content plane.
7. One floating Add task control.
8. Focused editor sheet.

## Shared palette

- Ink #0A0D14
- Mist #F1F3FA
- Muted #A0A9BB
- Violet #C3B4FF
- Aqua #9CE6DE
- Glass Base #171E2B
- Glass Raised #202A3A

Violet is used as a precise signal, not a dominant screen tint. Aqua supports secondary optical light and completed-state feedback.

## Material roles

- Content plane: no card, no blur.
- Floating action: shallow Clear glass, fine rim, low tint.
- Editor: stronger Regular glass, controlled depth, top-edge reflection.
- Fallback: opaque high-contrast dark material.

Task rows are never glass cards.

## Task and editor states

- Open tasks first; completed tasks second.
- Completion changes check mark, text treatment and progress while keeping completed text readable.
- Empty state: “Your day is open.” plus one clear capture instruction.
- Error state: plain text and retry.
- Editor: CAPTURE/REFINE label, title, optional detail, character count, inline validation and save feedback.
- Preserve existing title normalization, 120-character validation, Room persistence and task identity.

## Motion

- Completion: 180 ms.
- Progress: 260 ms.
- Editor: 220–280 ms.
- No continuous ambient animation.
- Reduced motion disables non-essential transitions.

## Verification truth

CI proves build/tests/lint and browser contract only. Real native screenshots, keyboard-visible device behaviour, GPU performance and physical-device acceptance require an Android emulator or device. Browser screenshots must come from the running branch/deployed preview, not generated artwork.
