# T700 Companion / brrWatch v0.4.9

## Zenith phone-side refresh

- Adds the shared glass appearance system, theme selection, reduced-motion behavior, reusable panels and controls, and a floating navigation dock.
- Refreshes the phone-only watch illustration, local wallpaper studio, and activity rings. Wallpaper edits and PNG export remain on the phone; no watch-face upload was added.
- Adds phone-only activity goals, current-connection summary freshness, and explicit unavailable states for measurements that are not verified.
- Adds searchable Settings groups for device, appearance, activity, diagnostics and media guidance; the Activity result opens the existing Health screen.
- Adds truthful dashboard state for connection, battery, time sync, reported model/firmware, current activity data, and local wallpaper selection.
- Adds static synthetic notification and call previews in Diagnostics. They do not create Android notifications or calls and do not read phone content.
- Preserves package `io.github.batmancpu.watchcompanion`, the permanent release signing certificate, watch identity checks, and read-only or one-shot existing watch operations.
- No Internet, notification listener, contact, SMS, call-log, firmware-update, or new watch-protocol capability was added.

This release's Android UI has passed repository unit tests and release lint/build gates. Physical-watch operation, physical-display time verification, TalkBack device review, and reference-device visual comparison remain unverified.
