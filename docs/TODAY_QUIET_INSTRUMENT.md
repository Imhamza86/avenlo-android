# Avenlo Today — Quiet Instrument implementation specification

This is the shared implementation contract for the native Today screen and the browser companion.

## Product-level decisions

- Today is the only screen in this milestone.
- The screen is a continuous content plane, not a dashboard of rounded cards.
- Tasks are the centre of the screen; glass is used only when it expresses spatial focus.
- The native Android app is authoritative. Browser storage is separate and local.

## Layout sequence

1. Date anchor: uppercase weekday and day/month, tracked micro-label.
2. Display title: “Today”, 46 sp native / 52–58 px browser.
3. Progress: “N of M complete” and a 2 dp/px line, no card or oversized badge.
4. “IN FOCUS” label and open count.
5. Open task rows, each at least 72 dp/px tall, with 48 dp/px completion target and fine separator.
6. Optional “COMPLETED” group after open tasks.
7. Empty state in the content plane, not inside a card.
8. Floating Add task action.
9. Focused editor sheet.

## Shared palette

- Canvas #0B1011
- Raised canvas #111918
- Mist #E8EBE4
- Muted #A2ACA7
- Quiet #71807A
- Accent #A8C9B8
- Accent soft #B7A9CE

## Material roles

- Content plane: no surface, no blur.
- Floating action: shallow clear glass, fine rim, low tint.
- Editor: stronger regular glass, controlled depth, top-edge specular response.
- Fallback: opaque high-contrast dark material.

Task rows are never glass cards.

## Task and editor states

- Open tasks first; completed tasks second.
- Completion changes check mark, text treatment and progress.
- Empty state: “Your day is open.” plus one clear capture instruction.
- Error state: plain text and retry.
- Editor: CAPTURE/REFINE label, title, optional detail, character count, inline validation, save feedback.
- Preserve existing title normalization, 120-character validation, Room persistence and task identity.

## Motion

- Completion: 180 ms.
- Progress: 260 ms.
- Editor: 220–280 ms.
- No continuous ambient animation.
- Reduced motion disables non-essential transitions.

## Verification truth

CI proves build/tests/lint and browser contract only. Real native screenshots, keyboard-visible device behaviour, GPU profiling and physical-device acceptance require an Android emulator or device. Browser screenshots must come from the deployed preview, not generated artwork.
