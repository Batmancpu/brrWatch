# brrMusic UI behavior contract — Android companion

Source: Batmancpu/brrMusic main at 20be225bed5f188312915fe7a1449d3312e8b338, GUIDELINES.md and CLAUDE.md. The owner requests A–Z UI parity in behavior, not music-specific features. All effects belong to the Android app, never the watch. Do not blindly copy GPL-3.0 integration or upgrade Compose/Kotlin merely for parity; verify licensing and API compatibility before adopting source. Use original compatible implementation where necessary.

| Reference component / rule | brrWatch mapping | Status at v0.4.6 |
|---|---|---|
| LiquidGlass, lightweightLiquidGlass, liquidGlassRim | shared glass material, optical nav, fallback | partial: optical nav only, gradient cards |
| FrostedTopBar, floating title, back pill, scroll title fade | every pushed screen | pending |
| FloatingTabBar, GlassSelectionPill, RubberStretch | Watch/Health/Customize/Settings | partial spring selection; drag and precise jelly parity pending |
| GlassJelly | interactive controls | partial press/release |
| IosSwitch, IosSlider, LiquidGlassThumb | appearance and phone-local crop controls | pending full thumb behavior |
| IosMenu / action menus / dialogs | applicable phone-only menus | pending where applicable |
| SettingsGroup, SettingsRow, SettingsSubRow, RowDivider, ChoiceGroup | grouped settings and nested pages | partial |
| SettingsPageTitle, SearchField | compact settings headers and search | partial |
| GlassSegmentedControl, PillSegmentedControl, LiquidThemeSelector | appearance and any existing local modes | pending |
| SfIcons, thumbnailBorder | original vector iconography, wallpaper previews | partial |
| BottomFadeScrim, TopFadeBlur | scroll edges | pending |
| Shared BAR_GUTTER/PAGE_GUTTER, theme typography, squircle shapes | shared design tokens | partial |
| reduceDynamicBlur, reduceAnimation, liquidGlass, frostedGlass, highPerformanceMode, lowRam | local preference and adaptive fallback | partial (live blur and reduced motion implemented) |
| strings.xml (English and Indonesian), searchable preferences, saved state | resources and preference registry | partial; migration pending |
| performance: state read in draw/layer, no per-frame allocations, lightweight fallback | frame timing and lower-spec testing | partial; hardware validation pending |

Acceptance: source-driven screen/interaction inventory, accessible touch targets, dark/light/large text, scroll state, no device side effects from appearance or navigation, no new permissions, no phantom health data. Music player, library, media streaming and unrelated brrMusic features are out of scope. Exact matching requires actual Android screenshots and device-side visual validation; no claim of completed parity before that.

## Source inventory and status update
Reference generic presentation families inventoried from brrMusic main: ContinuousCornerShape/SquirclePillShape; FrostedTopBar/PageChromeTint/TopFadeBlur/BottomFadeScrim; FloatingBottomBar/GlassNavBar/FloatingTabBar/GlassSelectionPill/RubberStretch; LiquidGlass/LiquidGlassThumb/BlurredBackdrop/OptimizedHaze; IosSwitch/IosSlider/GlassSegmentedControl/PillSegmentedControl/LiquidThemeSelector; GlassSearchBar/SearchField/SearchBottomField; IosMenu/IosMenuTouch/HeldContextMenu/MenuAnchor/LongPressOrigin/ContextClick; GlassJelly/DampedDragAnimation/JellyPopIn/InstantPress/TouchGlow/GlobeTouch/MacOSWindowMorph; theme, StatusBarIcons, Haptics, Common, Skeletons and CoverPlaceholder. Apply those with a counterpart in brrWatch; music-specific playback/library/casting/account/AI/remote-artwork behaviors do not create watch features. This batch implements a lightweight fixed glass header with partial scroll fade and separate subpage state, icon settings rows, search icon, segmented theme selector, glass-styled Material switches and crop readouts. Full native drag/stretched thumbs, menus, fade edges, resource migration, haptics and exact source parity remain pending, not claimed complete.


### Batch 2 test repair

Actions run `47678029934` compiled production code, then reported 97/98 tests passing. The only failure was a test's incorrect conversion of Compose Color's packed representation to ARGB; production token values were not implicated. Repair compares the color values directly. Rerun is pending. No visual parity gate is claimed passed yet.


## Batch 3 — reusable physical-watch illustration

**brrWatch source/destinations:** `WatchFacePreview.kt:PremiumWatchRenderer`, `WatchFacePreview.kt:WatchFacePreview`, `CompanionActivity.kt:WatchTab`; tests in `PremiumWatchGeometryTest.kt`. **Classification:** new procedural Compose Canvas/Box renderer, independently authored; no source image, GPL code, or bitmap art transferred. A single renderer supplies a curved black-metal case, matte strap and crown with the application display clipped at the verified ratio. Used in Watch and Customize. The screen content remains local; the renderer does not receive BLE state. Crop gesture and local export path remain unchanged. Geometry unit tests cover 240×286, scale and alternate dimensions. Source build/UI screenshot/physical appearance validation is pending; no photo-level match is claimed.


### Batch 4 — black-metal surface details

Updated `WatchFacePreview.kt:PremiumWatchRenderer` with low-contrast case rim reflections and short strap attachment bridges, using the existing shared render path. The details are original Compose drawing and do not add image assets or a dependency. Geometry and application-level rendering share the same profile; visual resource/performance review remains pending. Batch 3 CI run 47678841310 passed; Batch 4 CI not yet known.


### Batch 5 — wallpaper studio hierarchy

`CompanionActivity.kt:WallpaperTab` now presents shared `WatchFacePreview` first, then phone-local design selection/photo import, then crop and exact-target PNG export, followed by read-only display details and explicit unavailable upload status. `WatchFacePreview.kt` now gives the empty screen an explicit local preview label. Existing gallery, URI handling, crop math, decoder and export path are reused; no new watch commands/permissions. Automated CI pending at this entry; physical photo picker, export and UI inspection not performed.


### Batch 6 — wallpaper gesture/export geometry

`FaceLab.transformCrop` now keeps the source point beneath the gesture centroid fixed during pinch, combines pan with the same crop coordinate system, and clamps zoom to 1–5 and offsets to -1..1. `WatchFacePreview` delegates gesture updates to this pure function. Existing `cropRect` remains shared by preview and exact-size PNG export, with no upload path. New tests assert anchor preservation, pan direction and bounds; CI pending. Actual photo picker/PNG file output still requires device-side verification.


### Batch 7 — activity rings

`ActivityRings.kt` draws the directive-sized concentric rings and provides merged metric/status semantics. `CompanionActivity.HealthTab` binds only existing provisional daily values. Until local phone-only goals are implemented, progress is deliberately not inferred; the visible tracks and copy explain that state. Math is isolated and covered by `ActivityRingMathTest.kt`, including extreme integer values. No brrMusic code/assets/dependencies or watch writes were introduced. Exact Actions run `47750732203` passed. On-device appearance remains unverified.


### Batch 8 — activity ring motion

Fresh valid readings animate once with prescribed 100/160/220ms stagger and 1,300ms settle. New targets retarget from current progress without repeating entrance delays. Per-ring visible fractions are saveable across navigation and reset per connection/read session. Reduce Motion snaps to target. No repeated idle animation; physical frame capture and timing remain unverified. Exact run `47751520213` passed. Batch 7 run `47750732203` passed.


### Batch 9 — truthful health and local goals

Health shows the one-shot summary's actual phone receipt time and existing verified units. Optional phone-only steps, km distance and kcal goals are privately persisted after explicit save, validated before use, and never sent to the watch. Values and rings share synchronized entrance/retarget motion; foreground loss stops animation work. Unsupported health detail remains marked unavailable. No speculative history or polling. Exact run `47752689468` passed; phone UI and TalkBack checks not performed.


### Batch 10 — shared glass controls

The app-wide panel, primary/outline actions, switch, appearance segments, crop slider card and floating-dock backdrop now use the approved appearance custom values. Tint/rim/shadow style the controls; configured blur/refraction/saturation are confined to the dock backdrop. The local GPU backdrop samples only the app-owned page layer; blur is available from API31 and bounded lens/refraction from API33, with API26–30 gradient fallback and configurable high-performance/reduced-dynamic-blur fallback. No view/screen capture permission. Controls preserve Material accessibility semantics and 48dp targets; switch, segments and press use reduced-motion-aware motion. GPL source was not copied. Visual screenshot comparison remains unavailable, so parity is still partial pending visual validation. Exact run `47753925157` passed.


### Batch 11 — navigation drag and lens

The dock now supports continuous pill following during drag, release-to-nearest-tab snap, cancellation, preserved tap semantics, spring settling and reduced-motion direct movement. Supplied bar geometry and indicator rest/lift values are bound; local backdrop refraction is disabled at rest per `restLens=false` and enabled during drag/settle with the supplied lift parameters. Navigation selection remains independent of BLE. Unit tests cover pointer-to-index mapping and clamped snap. Exact run `47755594501` passed after three compile repairs: missing imports/duplicate declaration, Density-scoped pixel conversion, and removal of an invalid member import. Physical gesture and screenshot checks remain unavailable.


### Batch 12 — floating header and title motion

Shared floating header now crossfades title destinations over 180ms (snaps with Reduce Motion), truncates long titles within its available width, and uses a tested bounded scroll fade. Back button and copy action keep 48dp targets; nested Settings continues through platform BackHandler and page-local saved state. No source code copied. Exact run `47756429116` passed; no visual or predictive-back device capture.


### Batch 13 — Settings and contextual entry points

Phone settings retain category groups and multi-term search. Activity goals/readings now appear under the Activity category and route to the established Health screen, keeping local goals and actual watch data in one editing location. Appearance includes a confirmation-based reset for phone-only theme/motion/glass preferences; no watch state is changed. Empty search has an inline clear affordance and the new Activity row has a ring glyph. No brrMusic source copied. Exact run `47757208551` passed; no device-scale/TalkBack validation.


### Batch 14 — dashboard status and local diagnostics

The shared watch renderer remains the dashboard focal point and is labeled as a phone-only illustration. Dashboard now surfaces connection, battery and time-sync separately; reported model/firmware; current-connection activity availability; and selected local wallpaper state. Sync text reports only available evidence and still asks the owner to check the physical display after ACK. Diagnostics has static synthetic notification/call sample cards marked phone-only; they create no system notifications/calls and read no phone content. No brrMusic source copied. Exact run `47757942809` passed; no hardware/physical visual verification.


### Batch 15 — responsive and accessibility regression

Dashboard status reflows its connection/battery/time-sync summaries into two compact rows when available width is below 380dp. Valid battery graphics expose progress range semantics; text value remains visible. Shared glass renderer and other control families unchanged. No brrMusic source copied. Exact run `47758588063` passed; physical and TalkBack screenshot checks unavailable.


### Batch 16 — v0.4.9 release candidate

Release notes consolidate the phone-side Zenith work and retain the physical validation caveats. Candidate package/version is io.github.batmancpu.watchcompanion v0.4.9/code 14; the app's glass/watch/wallpaper rendering remains an Android phone UI and sends no wallpaper to the watch. Version-preparation commit passed Android run 47759205527 and release test/lint/build run 47759205516. Final signed production workflow pending; do not assume a public asset until release/API verification.


### Batch 16 — verified production release

Published v0.4.9/code 14 from db43976f00f81ee7b26c544feae875960049824c. Signed workflow 47759626220 passed release tests, lint, assembly, certificate check, alignment, package/SDK and privacy allowlist, and public release publication. Certificate SHA-256 d0a899f5b7e0cc246f1fdb50112b1e1e2e34a28ac5a032b68323e555b25e1153 matches v0.4.8. Public APK https://github.com/Batmancpu/brrWatch/releases/download/v0.4.9/T700-Companion-v0.4.9.apk; SHA-256 c636e8433999d77b2989c5d9cad34063833eee9ba9858619b1da79ad16c89776. Physical-device visual parity and watch operation remain unverified.
