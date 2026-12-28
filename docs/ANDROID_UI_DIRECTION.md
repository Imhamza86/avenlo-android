# Android UI Direction — Quiet Instrument

**Status:** New design direction implemented in the redesign branch; rendering review pending  
**Platform:** Native Android first  
**Brand:** Avenlo remains a working name; no final logo or monogram approved  
**Last reviewed:** 2026-12-28

## Design thesis

Avenlo Today is a quiet instrument for attention: a continuous, low-noise environment in which the day's tasks remain the visual centre. It should feel tactile and spatial without resembling a project dashboard or a stack of translucent cards.

The Liquid Glass reference is about material behaviour—light passing through layered surfaces, a clear sense of depth and responsive edge treatment—not about putting blur behind every component. Avenlo uses its own mineral palette and its own composition.

## Screen composition

1. **Day identity:** a small, tracked date label anchors the screen; “Today” is the single display headline.
2. **Progress instrument:** a compact completion statement and a 2 dp progress trace. No large percentage badge or separate progress card.
3. **Focus list:** open tasks appear first in a typographic list with hairline separators. Completed tasks form a quieter second group.
4. **Capture action:** one floating “Add task” control, treated as a distinct glass object.
5. **Editor:** a focused lower sheet with stronger source-backed glass, restrained lighting and high-contrast controls.

The screen remains a single Today destination. No Planner, Insights, Library or other placeholder modules are introduced.

## Visual tokens

| Token | Value | Role |
|---|---|---|
| Ink | #0B1011 | Mineral graphite canvas |
| Canvas raised | #111918 | Background depth layer |
| Mist | #E8EBE4 | Primary text |
| Muted | #A2ACA7 | Secondary text |
| Quiet | #71807A | Metadata and supporting text |
| Accent | #A8C9B8 | Mineral jade action and progress |
| Accent soft | #B7A9CE | Restrained secondary optical note |
| Hairline | rgba(232,235,228,0.13) | List separation |

Jade is the primary accent. Violet is no longer the dominant identity colour. Ambient light is directional and low intensity; it must never become a decorative object that competes with tasks.

## Typography

Use the platform system sans-serif in both implementations to keep the product's hierarchy consistent without remote font dependencies.

- Date: 11–12 sp/px, medium, approximately 1.5 tracking, uppercase.
- Main title: 46 sp native / 52–58 px browser, medium weight, tight display tracking.
- Section labels: 10–11 sp/px, semibold, tracked.
- Progress statement: 15–16 sp/px, medium.
- Task title: 15–16 sp/px, medium, 21–23 line height.
- Task detail: 12–13 sp/px, quiet colour.
- Editor title: 24–27 sp/px; field labels use tracked microcopy.

Do not introduce a decorative serif or a second display family until a licensed font and real-device rendering review justify it.

## Geometry and spacing

Use a 4 dp/px base rhythm.

- Main horizontal inset: 24.
- Date-to-title gap: 12.
- Header-to-progress gap: 34–36.
- Progress-to-list gap: 34–38.
- Task row minimum height: 72.
- Check and primary touch targets: at least 48.
- Editor top corners: 30.
- Floating action radius: 24.

Task rows are not individually rounded or bordered cards. A hairline separator gives the list rhythm and lets the content breathe.

## Material roles

| Role | Implementation | Use |
|---|---|---|
| Canvas | Dark mineral base with low-energy ambient fields | Full screen |
| Content plane | No container, no blur | Headings, progress and task list |
| Floating control | Haze Clear / CSS backdrop-filter, low tint and fine rim | Add task |
| Focused sheet | Haze Regular / CSS layered glass, stronger tint and top-edge reflection | Task editor |
| Fallback | Opaque high-contrast dark surface | When transparency is reduced or unsupported |

Glass is deliberately absent from the task rows. The sheet is the primary glass object because it changes spatial focus and sits above the content plane. The add action is a smaller, lighter object.

Native Haze tuning starts at a restrained 7–11% tint, 0.30–0.52 specular response and low ambient response. CSS uses a stronger blur only on the editor sheet, not on list content. Exact optical output is platform-dependent.

## Task states

- **Open:** full Mist title, muted optional detail, quiet outlined completion ring.
- **Completed:** same position and context, lower emphasis, line-through and filled jade check.
- **Empty:** no card. A small mineral marker, one concise sentence and a direct invitation to add a task.
- **Loading:** compact progress indicator in the content plane.
- **Error:** plain text and an explicit retry action; no decorative error card.

## Editor

The editor is a single-purpose lower sheet. It uses a tracked “CAPTURE” or “REFINE” label, a clear title, a title field with a visible character count, optional context and one full-width primary action. Fields use restrained underline treatment rather than generic outlined component boxes.

The sheet must scroll when the keyboard reduces available height. The primary action remains reachable. Validation is inline, saving is explicit, and successful writes are confirmed by the task stream.

## Motion

Motion is state-led and short:
- completion/check response: about 180 ms;
- progress trace: about 260 ms;
- editor entry/exit: about 220–280 ms;
- no continuous ambient animation.

Respect reduced-motion preferences. Never animate blur or lighting continuously.

## Acceptance gates

- [ ] Native and browser share the same hierarchy and semantic tokens.
- [ ] Task rows read as a list, not a card collection.
- [ ] The editor is the dominant glass surface.
- [ ] Text remains readable over all backdrops.
- [ ] Touch targets and semantics remain accessible.
- [ ] Keyboard-visible editor is inspected on Android and browser where possible.
- [ ] Actual native rendering and GPU behaviour are measured on a representative Android device.
