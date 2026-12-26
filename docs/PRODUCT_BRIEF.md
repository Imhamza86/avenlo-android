# Product Brief

**Product:** Avenlo (working name)  
**Platform:** Native Android first  
**Product phase:** Early implementation / first vertical slice  
**Primary experience:** Personal daily planning and follow-through  
**Last reviewed:** 2026-12-27

## 1. Product thesis

Avenlo helps people turn intentions into manageable action. It is a quiet workspace for deciding what matters today, capturing it quickly, and returning to it without guilt or friction.

The product should feel tactile, spacious and calm. Visual depth should make the interface easier to understand, not harder to read.

## 2. Problem hypothesis

People who balance classes, self-study, work and personal projects often scatter their plans across notes, calendars, reminders and task applications. The friction is not necessarily a lack of features. It is the repeated effort of deciding what matters now, translating that into a realistic plan, and finding the thread again after interruption.

This is a product hypothesis. It has not yet been validated through structured user research.

## 3. Initial audience

The initial design target is an Android-first student or independent learner who:
- balances scheduled commitments with self-directed work;
- prefers a simple daily plan over a complex project-management system;
- needs reliable offline access;
- wants useful progress feedback without competitive mechanics;
- values a polished interface but still needs speed, readability and accessibility.

## 4. Product principles

### Calm over pressure
No punitive streaks, public leaderboards, manipulative urgency or shame-based copy.

### Capture before configuration
A user should be able to create a useful task without completing a setup ritual.

### One clear next action
The Today surface should make the next useful action obvious.

### Trust through persistence
Saved work must survive process death, relaunch and supported app upgrades.

### Material with restraint
Glass is used to create hierarchy between layers. It is not a universal card treatment. High-density text and controls must retain contrast.

### Respect the device
Motion, blur and refraction must degrade gracefully and remain smooth on representative mid-range Android hardware.

## 5. Core jobs to be done

1. Capture a task with a title and optional detail.
2. Assign it to a day.
3. Review what is planned for today.
4. Edit a task without losing its context.
5. Mark it complete or reopen it.
6. Understand the day's remaining work at a glance.
7. Trust that changes are saved locally.

## 6. First release scope

### In scope for the first vertical slice
- Today task list.
- Task creation and title validation.
- Optional detail.
- Task editing.
- Completion and reopening.
- Local persistence through Room.
- Empty and populated states.
- Dark visual foundation and reusable material components.
- Automated domain and persistence tests.

### Candidate follow-on scope
- Date-based planner.
- Lightweight insights based on actual task history.
- Reminders with explicit permission and delivery semantics.
- Notes or saved resources, if validated as a distinct user need.
- Export and backup controls.

### Explicitly out of scope until justified
- Required accounts or cloud sync.
- AI-generated schedules or coaching.
- Social feeds, rankings and public productivity scores.
- Subscription and advertising systems.
- iOS client.
- Wearables and desktop clients.

## 7. Information architecture

| Destination | User question | First responsibility |
|---|---|---|
| Today | What matters now? | Daily task capture and completion |
| Planner | What have I planned? | Date-based review and rescheduling |
| Insights | What progress have I made? | Honest summaries from real data |
| Library | What do I want to keep? | Saved references, only when a real data model exists |

A destination must not ship as an empty navigation item. Until its underlying workflow is implemented, it should be hidden, explicitly marked as a preview, or treated as a later milestone.

## 8. Experience acceptance criteria

A first-time user should be able to:
- understand the Today screen without onboarding;
- create a task in one short interaction;
- distinguish open and completed tasks without relying on colour alone;
- edit a task and understand whether the change was saved;
- use the app with large text and screen readers;
- complete the core flow offline.

## 9. Product risks and open questions

| Risk / question | Why it matters | Resolution method |
|---|---|---|
| Working name is not cleared | Naming may conflict with existing products or marks | Brand, domain and store review before public release |
| Glass performance on mid-range devices | Blur and refraction can increase GPU work | Profile on physical devices; provide reduced-transparency fallback |
| Task versus session model | May change the data model and core interaction | Validate with real daily use before expanding schema |
| Planner complexity | Time-blocking can create unnecessary friction | Start date-based; add time slots only when proven useful |
| Reminder reliability | Android background and exact-alarm rules are strict | Define delivery semantics and permissions before implementation |
| Browser/native parity | The preview can drift from the app | Keep both implementations tied to the same acceptance criteria |

## 10. First vertical slice and release gate

**Create → observe → edit → complete → reopen → relaunch → verify persistence.**

The slice is complete only when:
- Room is the durable source of truth;
- DAO and repository behaviour are tested;
- UI state is lifecycle-aware;
- the debug build and lint pass;
- a physical-device smoke test is recorded;
- the browser companion clearly identifies itself as a separate implementation.

No engagement, retention or market-success targets are set before a real baseline exists.
