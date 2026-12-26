# Product Brief

**Product:** Avenlo for Android  
**Status:** Discovery baseline — subject to validation  
**Audience:** Initial personal use, with a path to a broader student audience  
**Platform:** Android first  
**Release posture:** Private development; no public-release commitment yet

## 1. Product intent

Avenlo should help a person turn intentions into manageable, focused action. It is not intended to become a noisy task database, a social leaderboard, or a guilt-driven streak tracker.

The first version should make a small set of daily planning and follow-through tasks feel clear and dependable.

## 2. Problem hypothesis

Students and independent learners often spread plans across notes, calendars, reminders and task apps. The resulting friction is not always a lack of features; it is the effort required to decide what matters now, translate it into a realistic plan, and return to it after interruption.

This is a hypothesis to validate through actual use, not a proven market finding.

## 3. Initial target user

The first target is a student who:
- balances classes, self-study and personal projects;
- wants a lightweight daily plan rather than a complex project-management system;
- uses an Android phone as a primary device;
- needs dependable local data and reminders;
- prefers calm, clear feedback over competitive productivity mechanics.

## 4. Product outcomes

The initial release should let a user:
1. Capture a task with a clear title and optional detail.
2. Organize tasks into a simple plan for a day.
3. See what is next without navigating a maze of screens.
4. Mark work complete, reschedule it, or leave it unfinished without losing context.
5. Review a useful summary of completed and remaining work.
6. Trust that saved information remains available after app restarts and device reboots.

These are candidate outcomes. Their scope and acceptance criteria must be refined before implementation.

## 5. Non-goals for the first release

- Multi-user collaboration or social feeds.
- Accounts, cloud sync or cross-device sync.
- AI-generated schedules or chat-based coaching.
- Subscription, payment or advertising systems.
- Public leaderboards, punitive streaks or engagement manipulation.
- iOS application.
- Wearable, desktop or browser clients.

## 6. Experience principles

- A clear primary action on each screen.
- Minimal setup before the first useful result.
- Fast capture and predictable editing.
- A visual hierarchy that works on small screens.
- Motion that communicates state, never delays basic tasks.
- Light and dark themes with tested contrast.
- Accessibility semantics and scalable text.
- No critical action represented by color alone.

## 7. Quality and trust requirements

- User actions that change data must persist reliably.
- Destructive actions require clear intent and appropriate recovery.
- Time-based features must define time zone, daylight-saving and missed-event behavior.
- Notification permission denial must not break core task management.
- The app must remain useful when offline.
- Errors should explain what happened and how the user can recover.
- No sensitive task content in diagnostic logs.

## 8. Open product questions

These must be resolved with prototypes and real use before they become implementation assumptions:
- Is the core organizing unit a task, a study session, or both?
- Should daily planning be time-blocked, list-based, or support both?
- What is the smallest meaningful progress summary?
- Which reminder behaviors are genuinely useful rather than noisy?
- What data should be included in Android backup, export and restore?

## 9. First vertical slice

The recommended first end-to-end slice is:

**Create task → view today's tasks → edit task → complete task → restart app → verify persisted state.**

This proves the essential data and UI path before adding timers, analytics, reminders or complex planning.

## 10. Success criteria for the first usable build

- A new user can create and complete a task without instructions.
- The main workflow works offline.
- Data survives process death and app restart.
- Empty, loading, error and populated states are designed.
- Automated tests cover domain rules and persistence.
- A real-device smoke test passes on the target Samsung Android device.
- Accessibility checks find no known critical blockers.

No numeric engagement or retention targets are set until there is a real user baseline.
