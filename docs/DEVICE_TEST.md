# Physical Device Smoke Test

**Purpose:** Validate the first native task workflow on a real Android device.  
**Status:** Awaiting first external device run.

## 1. Obtain the debug APK

1. Open the [Android CI workflow](https://github.com/Imhamza86/avenlo-android/actions/workflows/android-ci.yml).
2. Open the latest successful run.
3. Under Artifacts, download avenlo-debug-apk.
4. Extract the ZIP and locate app-debug.apk.
5. Install the APK on the Android device. Android may ask you to allow the file manager or browser to install this one application.

This is a debug build, not a production release. The artifact is temporary and is retained by GitHub Actions for a limited period.

## 2. Core workflow

- [ ] Launch Avenlo.
- [ ] Confirm the Today screen opens without a crash.
- [ ] Create a task with a short title.
- [ ] Create a second task with optional detail.
- [ ] Edit the first task.
- [ ] Mark one task complete.
- [ ] Reopen the completed task.
- [ ] Force-stop the app and launch it again.
- [ ] Confirm both tasks and their latest states remain present.

## 3. Visual and interaction review

- [ ] Glass surfaces remain legible over the background.
- [ ] The floating add action is easy to discover and tap.
- [ ] Task rows do not clip or overlap.
- [ ] The keyboard does not hide the task editor's primary action.
- [ ] Scrolling and completion transitions remain smooth.
- [ ] System status and navigation bars do not cover content.
- [ ] The app remains usable with larger system font size.

## 4. Report results

Record:
- Android version and device model;
- whether the app installed and launched;
- any crash or unexpected behaviour;
- whether task data survived force-stop and relaunch;
- whether the glass effect felt smooth, too strong or too subtle;
- screenshots or a short recording if something looks wrong.

Do not include private task content in screenshots. Remove personal notifications and unrelated account information before sharing device captures.

## 5. Interpretation

A successful CI run proves the project compiled, passed the configured unit tests and lint, and produced a debug APK. Only this physical-device smoke test can establish the first real-device result. It does not replace broader compatibility, accessibility or performance testing.
