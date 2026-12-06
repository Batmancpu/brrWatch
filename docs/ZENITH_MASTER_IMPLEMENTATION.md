# brrWatch — Luna GO Implementation Directive

**Directive:** `BRRWATCH-ZENITH-LIQUID-GLASS-GO-20261206`  
**Target repository:** `https://github.com/Batmancpu/brrWatch`  
**Target branch:** `main`  
**Reference repository:** `https://github.com/Batmancpu/brrMusic`  
**Application ID:** `io.github.batmancpu.watchcompanion`  
**Final delivery:** One permanently signed, public GitHub Release APK compatible with Obtainium  
**Execution trigger:** Start immediately on receipt of the authorized launch prompt in any Work chat.

---

## 1. Execution contract

You are the implementing agent in the Work chat receiving this repository handoff. The owner has authorized the complete implementation. When the owner sends `GO`, begin work immediately. Do not respond with another plan, ask the owner to approve routine batches, or stop after a partial visual prototype. Continue through implementation, verification, repair, and the final release.

The owner does not want to troubleshoot Gradle. **Do not make local Gradle availability a prerequisite.** If Gradle or Android SDK is missing, broken, or unavailable in the current shell, use the repository’s GitHub Actions workflow as the build and test machine. Commit and push safe batches, identify their exact workflow runs, poll until each run reaches a terminal state, inspect failures, fix their root causes, and run the corrected commit again. Continue this cycle through success. Never say a workflow passed while it is queued, in progress, cancelled, or failed.

Work only as long as the live chat and available tools permit. Do not claim that you can continue unattended after the session ends. If a hard capability or credential blocker prevents further action, complete all independent safe work first, leave an exact repository handoff and workflow state, then tell the owner precisely what is blocked and the smallest required action. Do not replace this with a vague “Gradle issue.”

### Completion means all of the following

1. The applicable implementation batches below are complete, or any genuinely blocked item has a documented technical reason and safe fallback.
2. The production source has been tested through the repository’s actual CI path, with failures repaired and rerun.
3. The signed production APK corresponds to the final release commit and passes the repository’s signature/package/permission checks.
4. A public, non-draft, non-prerelease GitHub Release has the APK attached and is directly usable by Obtainium.
5. The final report distinguishes source inspection, automated tests, emulator checks, and physical-device checks. Do not claim checks that were not performed.

---

## 2. Product objective

Transform brrWatch into a polished, premium Android T700 Pro Max companion. Zenith/BR Music defines the shared application visual language, material behavior, component construction, and interaction motion. brrWatch defines its actual watch functionality and safety rules. The physical watch reference images and numerical specifications define the watch illustration and activity-ring appearance.

This is a complete application-wide presentation overhaul, not a superficial theme. Apply a coherent Liquid Glass material system, floating navigation dock, floating headers, matching buttons and controls, Settings architecture, contextual overlays, physical watch rendering, wallpaper studio, and data-driven health dashboard. Preserve the current application architecture and authorized hardware behavior. Reuse mature reference source where legally and technically compatible; otherwise document constraints and create a compatible implementation that uses the same design tokens, geometry, and motion contracts.

This version is standalone: use the detailed appendix below and the current repository instructions. Do not require access to the previous conversation.

### Priority order

1. Physical-watch safety.
2. Functional correctness and truthful data.
3. Privacy and least permissions.
4. Source fidelity to Zenith’s applicable design system.
5. Physical watch renderer and activity-ring quality.
6. Coherent Liquid Glass across all screens.
7. Performance, accessibility, and compatibility.
8. Signed production delivery.

---

## 3. Non-negotiable safety, privacy, and scope

### Physical watch boundary

All visual work is in the Android companion. Never modify watch firmware or watch UI. Never implement or invoke firmware flashing, OTA/DFU, bootloader, factory reset, unknown or destructive writes, guessed BLE commands, unverified watch-face/wallpaper transfer, unauthorized pairing/bonding, or unrelated Bluetooth audio-profile changes. Do not bypass an existing safety gate. Do not add health queries or hardware operations just to populate a screen.

Preserve exact watch identity checks, discovery filters, GATT verification, existing safe connection flow, existing clock-sync operation, operation confirmations, and existing authorized command semantics. Navigation, appearance, Settings, and animation callbacks must not trigger extra watch operations. Keep wallpaper work phone-local and export an exact 240 × 286 PNG. Only describe physical upload as available if a target-specific transfer path and completion behavior are already verified and authorized; current known blockers mean the safe default is unavailable.

The known target display profile is 240 × 286 pixels (120:143), H22 / LY726, configuration 0, algorithm 2. Other project identity/device facts must be read from the current repository and reconciled with current evidence; do not infer hardware capabilities from marketing names or unrelated bundled SDKs.

### Health-data truthfulness

Use only existing, verified device measurements and their documented units. Distinguish measured zero, missing, stale, unsupported, and unverified data. Never fabricate heart rate, oxygen, blood pressure, exercise, sleep, history, trends, goals from the watch, or achievements. Phone-local goals must be labeled local and must never be sent to the watch. Synthetic values may appear only in clearly labeled previews/tests.

### Privacy

Import only the sanitized appearance configuration supplied by the owner and applicable presentation source. Do not import brrMusic databases, history, profiles, credentials, cookies, tokens, private endpoints, personal preset IDs, unrelated network functions, media services, caches, or analytics. Do not add Internet, notification-listener, contacts, SMS, call-log, or unrelated accessibility permissions. Do not commit private APKs, backups, device identifiers, secrets, or personal captures. Audit transferred source and final permissions.

### Licensing

Read both repositories’ current license and project instructions before copying. Record the precise reference commit. Preserve notices and attribution if source is reused. The reference repository is GPL-3.0 according to the current audit; check brrWatch’s current licensing and compatibility before importing code. Do not blindly copy files or dependencies. If a licensing constraint prevents direct transfer, record it and implement a legally compatible equivalent. Do not alter brrMusic.

---

## 4. Required repository audit before edits

Inspect the current `main` HEAD, worktree state, latest commits/releases, open or active Actions runs, workflows, package identity, version metadata, build/signing configuration, code architecture, tests, UI, shaders, wallpaper export, health decoder, BLE boundaries, permissions, and safety docs. Read all instructions and handoffs named by `AGENTS.md`, including current project state, decisions, device profile, release process, privacy audit, UI parity ledger, and latest session log. Treat live source and current project instructions as authoritative over stale release notes.

Inspect the current brrMusic reference source and record the exact commit. Locate real implementations rather than assuming the class names in the master inventory exist. Identify equivalent source files, dependencies, license requirements, behavior, and compatible adaptation path. Do not invent source symbols or claim a component was imported when it was recreated.

Before each remote write, verify the expected parent commit and current `main`; never overwrite concurrent owner work, force-push, reset `main`, or publish a release from an unrelated commit. Keep `main` as the project’s established workflow requires. If this environment lacks authenticated `git push`, use an available authorized GitHub connector/API to create the same expected-parent commit safely. If no authorized write path exists, continue local review and preparation, then name the precise access blocker.

---

## 5. Gradle and GitHub Actions operating procedure

The owner explicitly wants the project to keep building without manual Gradle troubleshooting. Follow this procedure for every substantive implementation batch:

1. Inspect repository instructions, `gradlew`/wrapper availability, current workflow files, Java/Android SDK configuration, and current run state. Do not install arbitrary toolchains or change Gradle/Compose versions solely to make the local shell build.
2. If local Gradle and Android SDK are complete and compatible, local checks may be used. If either is missing or fails for environment reasons, move to the existing GitHub Actions workflow. The remote runner is the expected fallback.
3. Keep each commit coherent and buildable. Update required project handoff documents in the same commit as each substantive source change.
4. Push only after checking that the remote ref still equals the expected parent. Immediately resolve the exact workflow run triggered by that exact commit SHA and push event. Do not confuse it with an older or unrelated run.
5. Poll Actions while queued and running. Give concise progress updates during long work. At terminal status, inspect job summaries and logs, not just the run’s green/red badge.
6. On failure, identify the first relevant error and root cause. Fix source, workflow, SDK setup, lint, tests, signing, or packaging as appropriate. Do not hide a failure by weakening acceptance checks, deleting tests, disabling safety verification, skipping signing verification, or editing release metadata dishonestly.
7. Commit the repair with the failed commit as parent (after rechecking current remote `main`), then poll the new exact run to completion. Repeat until required checks pass or a concrete external blocker is demonstrated.
8. Avoid duplicate workflow dispatches while an equivalent run is already active. Rerun only when the cause is transient or the exact failed run needs a rerun; otherwise fix the cause and push a new commit.
9. If Actions fails because a required secret is absent, never print secret values, create a replacement signing key, or change the signing identity. Finish all independent work and tests first. Report the exact missing secret name only if workflow configuration exposes that name, why the final signed release is blocked, and the owner’s smallest required setup step.
10. For the final production release, verify the release-specific workflow corresponds to the final release commit, then poll through upload/publication and independently verify the actual release and APK asset.

A successful debug APK build is useful CI evidence but does not equal the final signed release. A previous release’s signature or successful workflow does not prove the new APK is signed with the same permanent certificate.

---

## 6. Source reuse and parity record

Prioritize (1) direct compatible source reuse, (2) extraction into a small shared presentation module, (3) thin watch-data adapters, (4) documented compatibility changes, and (5) new implementation only when needed. Do not build parallel glass, button, switch, slider, or navigation engines if the reference already supplies compatible ones. Preserve reference behavior, units, and animation contracts. Do not introduce incompatible major dependencies merely to simplify transfer.

Maintain `docs/BRRMUSIC_UI_PARITY.md` as a source-to-destination ledger. For each applicable family record reference commit, original source path, destination path, license/dependencies, transfer classification, changes, geometry/material/motion/gesture/accessibility differences, fallback, evidence, and open limitations. Use honest classifications: directly reused, extracted, thin adapter, compatibly adapted, already present and verified, new because no equivalent exists, not applicable, or blocked. A similar name is not proof of parity.

Create a development-only component comparison gallery or harness when practical. Compare equivalent components over controlled content and backgrounds. Do not ship debug-only controls to production.

---

## 7. Appearance and design-system requirements

Apply the owner’s exact sanitized Zenith appearance values as the initial defaults. The complete JSON preset appears in the appendix; preserve all values and floating-point precision. Read the actual source to interpret units, ranges, sentinels, quality, precedence, and state semantics. Do not treat them as arbitrary Compose values, apply multipliers twice, or leave them disconnected from runtime rendering.

Defaults: system theme, clear Liquid Glass on supported devices, frosted mode off, normal motion on, dynamic blur reduction off, high-performance mode off, reference red ordinary accent, and source typography. Respect explicit existing user preferences, system accessibility, device compatibility, and reduced motion without resetting unrelated preferences. Keep health ring colors and semantic connection/warning/error colors independent from the ordinary accent. Exclude music-player geometry from brrWatch unless a suitable existing watch status component actually needs it.

Use one central token system for color roles, typography, shapes, spacing, touch targets, materials, and motion. Keep light and dark modes deliberately tuned. Use continuous/squircle shapes from source equivalents where applicable. Support system bars, edge-to-edge insets, keyboard, gesture and three-button navigation without obscuring controls. Use accessible 48 dp targets unless a demonstrated platform-specific constraint requires a documented adjustment.

The glass must look and behave like a curved optical material where the source renderer supports it: application-local backdrop, blur, refraction, tint/saturation, optical displacement, highlights/rim, controlled depth/shadows, geometry, clipping, and GPU compositing in the correct source-defined order. Do not substitute transparent rectangles, gradients alone, or generic Material controls with glass behind them. Use strong interactive glass selectively; preserve readable, crisp activity rings, charts, wallpaper, and text. Do not request screen capture permission; sample only application-owned content.

Use compatible rendering tiers: premium rendering on supported Android 13+ devices, a correct API 26–32 fallback, and graceful shader/performance fallbacks. Keep geometry, interaction, contrast, and accessibility in fallbacks. Do not force a low-quality mode on the owner’s Android 15 target without evidence.

---

## 8. Motion, navigation, and shared components

Reuse actual source spring, damping, easing, velocity, gesture interruption, stretching, compression, refraction, lift, settle, contextual morph, and haptic behavior. Do not replace custom interactions with generic ripples where the source uses its own physics. Respect system animation and haptic preferences. Reduced motion must remove/reduce movement while preserving immediate function.

### Floating navigation

Preserve four destinations: Watch, Health, Customize, Settings. Transfer/adapt the actual floating dock and optical selection lens. Apply the owner’s exact supplied geometry and indicator values from the master specification, in the units and semantic states established by source. Support tap selection, drag across the dock if source supports it, cancellation, rapid switching, interruptible settling, correct insets, and saved tab/scroll/edit state. Keep tab changes isolated from BLE operations. A flat colored pill in a rounded rectangle is not accepted as the optical indicator.

### Headers and reusable controls

Use matching floating title/back controls, scroll-edge fades, buttons, icon buttons, primary/secondary/destructive actions, switches, sliders/thumbs, segmented controls, search fields, grouped Settings rows, menus, dialogs, bottom sheets, loading/error/empty states, typography, iconography, focus, and accessibility. Equivalent buttons must preserve source geometry, material, label/icon alignment, idle/pressed/released/disabled/loading states, and haptics. The Settings experience receives the same parity attention as the dashboard.

Every custom watch-specific component consumes this shared system. Do not retain unrelated Material styling in deep Settings pages or the wallpaper editor.

---

## 9. Watch, wallpaper, health, dashboard, and Settings

### Shared physical watch renderer

Implement/refine one reusable `PremiumWatchRenderer` for Watch, Customize, and any applicable device preview. Keep exact 120:143 display geometry and proportional scaling. Build efficient, cached ordered layers for shadow, straps, attachment/contact shading, crown, side button, black metallic case/reflections, bezel, display content, curved cover glass, and restrained highlights. Target polished jet-black metal and matte black silicone; avoid cheap chrome, thick silver outlines, plastic shading, or excessive glare. Keep the actual watch rendering stationary while wallpaper content is cropped. Prefer Compose Canvas/cached vector geometry; no heavy 3D engine or idle animation.

The master specification’s exterior dimensions are visual estimates. Refine them against the owner’s images if available; state explicitly if photographs cannot be accessed. Never claim photo-level verification without inspection.

### Wallpaper studio

Make the physical watch the visual focus. Include floating back/title, watch preview, exact resolution, original wallpaper collection, local photo import, selected state, reference slider/thumb, pan/zoom, zoom readout, reset, export, and truthful transfer availability. Only wallpaper content moves inside the clipped display. Reuse one crop transform for preview and export. Export exactly 240 × 286 pixels, without case/strap/bezel/reflections/shadows/UI unless an explicit export mode requires it. Respect orientation, bounded memory, image quality, and existing authorized import without unnecessary permissions. Preserve current procedural wallpapers. Avoid remote downloads. Keep unavailable physical transfer visible as unavailable, never as a working upload button.

### Activity rings and health

Implement reusable thick three-ring Canvas activity graphics with the specified 280 dp reference geometry (radii 116/84/52 dp, stroke 28 dp, 4 dp separation, 12 o’clock, clockwise), rounded endpoints, dark color-matched tracks, saturated angular gradients (pink/red, electric green, cyan), and restrained endpoint overlap depth. Scale proportionally and bound over-goal rendering while keeping exact accessible percentages. Missing/unsupported data must not look like zero.

Map rings only to verified supported metrics (the candidate mapping is steps, calories, distance; confirm decoder semantics first). Do not substitute Apple’s Move/Exercise/Stand claims. Provide clear units, freshness, goal provenance, and unavailable states. Avoid fabricated charts/history/medical values.

When valid data is first presented in a fresh session, animate rings and numbers from zero toward actual target values in a restrained roughly 1.1–1.4 s entrance with a small stagger. This is presentation-only state. Animate valid later readings from current display values; retarget smoothly if readings change. Preserve completed state across tab switches, recomposition and rotation; avoid replay after returning; stop work when idle/backgrounded; support reduced motion and deduplicated genuine goal completion. Use real data, never a fixed fake sequence. Test zero, partial, 100%, over-goal, extreme values, missing/stale/invalid data, lifecycle, and numerical synchronization.

### Dashboard, Settings, diagnostics

Make the shared watch renderer the dashboard focal point. Show truthful model, connection, battery, time-sync, wallpaper, health, device-info, and existing supported actions. Keep connection, battery, and time-sync separate. Preserve current foreground discovery/verification/connection and authorized clock sync, opt-outs, safety checks, and lifecycle. Do not add health polling or speculative commands. Use SettingsGroup/Row/SubRow architecture and searchable appearance/watch/activity/advanced settings appropriate to existing capabilities. Persist preferences safely, restore search/scroll/edit state, preserve resource strings and no personal brrMusic data. Keep diagnostics and synthetic notification/call previews truthfully labeled and local; do not add notification/contacts/call permissions. Preserve earbuds and unrelated devices.

---

## 10. Implementation batches and gates

Complete the following in order. A batch may be split into smaller commits if that keeps the default branch buildable. Update repository handoff docs in every substantive commit. Do not publish a production release per batch.

| Batch | Work | Gate before proceeding |
|---|---|---|
| 1. Baseline and source audit | Read all project instructions; record baseline/active runs/releases; inspect source, license, dependencies, protected operations; source-to-destination map. | Verified audit and provenance ledger; no assumptions about live source. |
| 2. Shared engine foundation | Central tokens/theme, exact preset schema and runtime bindings, material roles, source-compatible rendering/motion primitives, fallbacks, key shared components. | Configuration demonstrably reaches renderers; representative visual/interaction checks. |
| 3. Physical watch geometry | One renderer, exact display ratio, shared usage, case/strap/crown/button/bezel layers. | Geometry tests and scale consistency. |
| 4. Watch materials | Refine metallic case, curved glass, strap, reflections and cached drawing. | Appropriate reference comparison, resource use bounded. |
| 5. Wallpaper studio layout | Rebuild hierarchy around shared watch; apply shared chrome/buttons/gallery; preserve local-only export and safe unavailable transfer. | Full usable layout across relevant sizes. |
| 6. Wallpaper gestures/export | Pan, pinch, anchored transform, bounded crop, reset, slider, crossfade, exact shared transform. | Crop/export tests; exact PNG is 240 × 286 without watch decorations. |
| 7. Activity ring graphics | Geometry, colors, gradients, tracks, missing/zero/over-goal handling. | Geometry/data tests and bounded rendering. |
| 8. Activity animation lifecycle | Fresh-session entrance, first valid arrival, synchronized values, retargeting, state preservation, reduced motion, idle. | Lifecycle/animation tests; no replay/idle work defect. |
| 9. Health experience | Hero rings, actual values/units/freshness, supported detail, local goals, unavailable states/history only if real. | Data integrity and accessibility review. |
| 10. Full material/component parity | Finish glass renderer and config binding; cards, buttons, switches, sliders, segmented controls; remove duplicate styling. | Static and animated parity evidence; fallback verified. |
| 11. Navigation dock | Source dock/lens, supplied exact geometry/settings, drag/tap/settling/state/insets. | Gesture/state tests; no hardware side effects. |
| 12. Headers/transitions | Floating headers/back, scroll fades, page transitions, predictive/system back, saved state. | Navigation/scroll regression checks. |
| 13. Settings/contextual UI | Groups, rows, search, toggles, menus, dialogs/sheets, theme and appearance preferences. | Search/persistence/component parity/accessibility checks. |
| 14. Dashboard/diagnostics | Shared renderer, truthful states, existing auto-connect/time-sync, safe previews and diagnostics. | Protected operations unchanged and audited. |
| 15. Full polish/regression | Both themes, static and animated comparisons, scrolling, memory, accessibility, responsive screens, defect repair. | All available required checks pass; remaining physical-only checks labeled. |
| 16. Release | Final safety/privacy/diff audit, final version bump, signed production build, public release and Obtainium verification. | Exact final commit’s release passes all checks; APK and signature verified. |

Do not claim a gate is passed merely because code compiles. Keep a checklist of evidence classified as source-verified, automated-tested, emulator-verified, or physically verified. A blocked item must name cause and safe alternative.

---

## 11. Testing, visual verification, and performance

Preserve existing tests and add targeted tests for configuration values/precedence/migration, runtime binding, renderer geometry, wallpaper transform parity/export bounds, ring math and invalid/missing/stale data, animation lifecycle, button/switch/slider/menu/search behavior, navigation state, accessibility semantics, and protected hardware-operation call sites. Use repository CI’s actual test tasks. Run lint if configured. Fix failures rather than deleting or weakening tests.

Compare equivalent components, not unrelated screen content. When reference app/runtime is available, compare controlled screenshots and interaction frames at matching Android version, density, font scale, theme, dimensions, and background. Examine buttons at idle/press/release/disabled/loading; dock at resting/lifted/dragging/settling; Settings groups and controls; glass over light/dark/high-contrast/moving backdrops. Inspect intermediate frames; static screenshots do not prove animation parity.

Verify Watch, Health, Customize, Settings, search, menus, dialogs, diagnostics, light/dark, large text, reduced motion, TalkBack semantics, edge insets, gesture/three-button navigation, keyboard, portrait/landscape and smaller screens where tooling permits. Profile only when tooling is available. Do not claim jank percentage, 120 FPS, actual device connection, time sync, upload, or physical acceptance without measurement/evidence. Reuse caches/draw-phase reads and avoid per-frame object allocations, repeated full-screen blur, unbounded bitmaps, and infinite idle animations.

---

## 12. Documentation, commits, and workflow tracking

Follow current `AGENTS.md` exactly. At minimum, every substantive batch commit must update `NEXT_AGENT_PROMPT.md`, `docs/PROJECT_STATE.md`, `docs/SESSION_LOG.md`, and `docs/BRRMUSIC_UI_PARITY.md` when source work or parity status changes. Update `docs/DECISIONS.md` only for durable decisions. Preserve history and record actual work, source/destination SHAs, files, provenance, tests, Actions run IDs/results, failures/fixes, safety/privacy audit, limitations, and next concrete action. Never claim a result not obtained.

Keep a live workflow table in the session log or current handoff:

| Commit SHA | Workflow/run ID | State | Failing job/step | Repair commit | Final result |
|---|---|---|---|---|---|

Do not begin a dependent release action while its required code workflow is still pending. Continue polling each applicable run to terminal state. If system/tool limitations interrupt polling, record the run URL/ID and last observed state so this chat can resume the exact run.

---

## 13. Final signed release and Obtainium delivery

Preserve package `io.github.batmancpu.watchcompanion`, current permanent signing identity, release process, and monotonically increasing version code. Do not create a new key or rotate signing credentials. Build one consolidated final release after all applicable batches pass.

Before reporting release success, verify against the exact final release commit:

- unit and required automated tests pass;
- lint passes if configured;
- production variant builds;
- APK exists and is the artifact from this run/commit;
- package ID, version name/code, SDK metadata and alignment are correct;
- APK signature verifies and signing certificate matches the existing permanent release identity;
- permissions are expected and no Internet/notification-listener capability was introduced;
- checksum is computed from the final APK;
- GitHub Release is public, not draft, not prerelease, with direct APK asset suitable for Obtainium;
- the release and asset are actually accessible.

Do not publish an unsigned debug APK as the final production answer. If no authorized release credential/signing secret is available, finish all safe implementation and CI tasks, then state that only the identified signing/publication setup blocks the final Obtainium delivery. Never invent or silently substitute a key.

---

## 14. Final report format

When complete, give a concise but evidence-based report with:

1. What changed and what source was reused/adapted/newly built.
2. brrMusic source commit and final brrWatch commit.
3. Component provenance and any remaining justified differences.
4. Watch renderer, wallpaper, rings, health mapping, navigation, Settings status.
5. Tests, lint, visual/emulator/physical checks actually run.
6. Every relevant Actions run ID and terminal result, including repaired failures.
7. Safety and privacy audit results and limitations.
8. Release version name/code, APK size, SHA-256, permanent-signature verification, direct release/APK link, and Obtainium availability.
9. Remaining physical-device acceptance checks or blockers.

Do not confuse a successful CI build with visual parity. Do not confuse UI tests with hardware safety. Do not hide a failed or unavailable check. Do not stop after early batches when later authorized batches remain.

---

## Start instruction

On receiving the authorized launch prompt or `GO`, start at Batch 1, inspect the current repository state, and proceed sequentially. The owner has already authorized all routine implementation, test, repair, commit, push, workflow-monitoring, and final-release work under these constraints. Do not ask for repeated approval between batches.

## Appendix A — exact approved appearance preset (Zenith 16.1.0.5)

Interpret all units and sentinel values using the actual reference source. Preserve precision, map revised schemas explicitly, and test renderer binding.

```json
{
  "liquid_glass": true,
  "frosted_glass": false,
  "glass_clarity_level": 0.0,
  "reduce_animation": false,
  "liquid_flow_motion": true,
  "reduce_dynamic_blur": false,
  "progressive_blur": false,
  "high_performance_mode": false,
  "canvas_live_blur_panels": true,
  "theme_mode": "SYSTEM",
  "app_font": "DEFAULT",
  "accent_color": "RED",
  "preset": {
    "level": 0,
    "frosted": false,
    "custom": {"blur":1,"saturation":1,"tint":1,"refraction":1,"refractionWidth":0.7986394762992859,"depth":false,"rainbow":-1,"rim":0.9662677645683289,"shadow":1,"quality":1},
    "indicator": {"restLens":false,"restRefraction":0,"restRefractionWidth":0.20000000298023224,"liftRefraction":0.9300000071525574,"liftRefractionWidth":0.46000000834465027,"rainbow":1,"depth":true,"blur":1.0042724609375,"saturation":1.005046010017395,"brightness":1.0189095735549927,"fill":1.00146484375,"rim":0,"innerShadow":0,"innerRadius":0,"shadow":1,"lift":0,"iconLift":0,"squash":2.000732421875},
    "bar": {"tabIconSize":23.5,"tabPadding":4,"labelGap":1.5,"pillInset":4.5,"playerHeight":42.5,"playerArt":30.399999618530273,"playerTitleSize":12.5,"playerArtistSize":12,"componentGap":8.5,"sideMargin":18,"bottomLift":6,"inlineGutter":23.5,"inlineGap":6,"inlineLift":7,"edgeDepth":1.7000000476837158}
  }
}
```

### Component inventory to verify against real source

LiquidGlass, lightweightLiquidGlass, liquidGlassRim, LiquidGlassThumb, BlurredBackdrop, OptimizedHaze, FrostedTopBar, PageChromeTint, FloatingBottomBar, GlassNavBar, FloatingTabBar, GlassSelectionPill, RubberStretch, GlassJelly, DampedDragAnimation, JellyPopIn, InstantPress, TouchGlow, MacOSWindowMorph, IosSwitch, IosSlider, GlassSegmentedControl, PillSegmentedControl, LiquidThemeSelector, GlassSearchBar, SearchField, SearchBottomField, IosMenu, IosMenuTouch, HeldContextMenu, MenuAnchor, LongPressOrigin, ContextClick, SettingsGroup, SettingsRow, SettingsSubRow, ChoiceGroup, SettingsPageTitle, RowDivider, TopFadeBlur, BottomFadeScrim, ContinuousCornerShape, SquirclePillShape, SfIcons or compatible icon system, thumbnailBorder, StatusBarIcons, Skeletons, Haptics. Audit all button/card/dialog/sheet/text-field families even if not listed. Record actual file names and deviations.

### Watch visual specification

Original procedural render. Reference dimensions: display 192 × 228.8 dp, case approximately 220 × 260 dp, outer corner curvature 48–55 dp, strap width 125–145 dp, total preview height 360–390 dp. Exterior geometry is estimated, display ratio exact. References described by owner: close-up black watch with thick three rings, black smartwatch with black strap and metallic fitness award, black watch face with restrained colored highlights. No proprietary artwork or fonts. Reference photographs are not embedded; compare when available.

Ring palette: outer #FF375F, #FF1654, #FF0038, track #40101D; middle #D4FF00, #A8FF00, #70E800, track #293B09; inner #00E5D4, #00D6E7, #00B8D4, track #073638. Tracks first, outer begins around 100 ms, middle 160 ms, inner 220 ms; settle around 1300 ms. Do not invent goals. Preserve validated phone-local goals and explicit user choice, no goal commands.

Watch-specific fallback dark tokens: background #08090B, elevated #15161A, glass tint #30323A, primary text #F5F5F7, secondary #9698A2, semantic blue #3485FF, connected #35D479, warning #FFAD32, error #FF4655. Shared source tokens take precedence. Page gutter 20 dp; common spacing 8/12/16/24/32 dp; main cards 24–30 dp, secondary 18–24 dp. Preserve source geometry wherever applicable.

### Execution checkpoint

At preparation, main was 5f1df5f509d725d8ddd93b7055b291cbcb73802e, latest verified signed release v0.4.8 (13). No UI implementation was committed by the planning chat. A previous scratch-only ring prototype was not validated and is not part of this handoff. Begin from actual current main, not that prototype. Existing CI installs Gradle 8.9, JDK 17 and Android SDK 35. The planning environment lacked local Gradle and authenticated shell GitHub push; the authorized GitHub connector can be used for blob/tree/commit/ref operations, with expected parent SHA and no force push. Prefer actual available tools in the new chat.

Do not end a turn merely to announce progress. Continue tool calls while work remains. Checkpoint after every batch. If a platform interrupts execution, the repository handoff must contain the exact completed batch, last verified SHA, run IDs and next action so execution resumes without repeating completed work.
