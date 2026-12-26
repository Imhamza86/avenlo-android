# Avenlo Android UI Direction

**Surface:** Native Android application  
**Mode:** Operate  
**Audience:** Students and independent learners using an Android phone as their primary planning device  
**Job:** Capture, review, edit and complete today's meaningful work without friction

## Direction contract

**THESIS:** Avenlo should feel like a quiet, tactile workspace with depth—not a generic task list and not an iOS imitation.

**OWN-WORLD:** A dark mineral foundation, cool translucent layers, restrained violet and aqua light, precise typography, fine material edges and consistent line icons. Glass is functional layering: it separates focus, navigation and supporting context, never a blur effect applied everywhere.

**STORY:** The first screen answers three questions immediately: what day is this, what matters today, and what remains. One action captures a task; direct manipulation completes or edits it. No streak pressure, fabricated progress or empty feature theatre.

**FIRST VIEWPORT:** A compact date and human headline; a restrained progress surface; the focus list with clear task rows; one floating capture action; Material navigation at the bottom. The layout respects Android system bars and scales to larger widths.

**FORM:** seed: none (pinned). The user explicitly requires a glass aesthetic across the app and a parallel preview, while keeping the temporary prototype mark non-final.

**FINISH:** "unreviewed and undocumented is unfinished; this build ends with the finish review, the verdict, DESIGN.md, and every shipping raster carrying its provenance"

## Native interaction rules

- Material 3 owns navigation, dialogs, semantics and system interaction.
- Compact widths use a 3–5 destination navigation bar; expanded widths will move to a rail.
- All primary touch targets are at least 48 dp.
- The Android system Back gesture remains authoritative.
- Motion communicates state and respects reduced-motion settings.
- Light theme, adaptive layout and larger text remain explicit quality work.

## First vertical slice

Create task → view today's tasks → edit task → complete task → restart app → verify the task remains in Room.
