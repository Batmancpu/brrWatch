# Test matrix — updated 2026-12-06
## Current Zenith execution checkpoint
Batch 5 source `6f07b1ba3249890d1d0a13f226e5597603bbac42` passed Android run `47679452401` through unit tests, assemble, APK signature/alignment, metadata/privacy checks and artifact upload. Batch 6 adds pure centroid-anchored gesture math and focused unit tests while preserving the shared preview/export transform; its exact workflow is pending. No user photo import or real PNG inspection has been performed.

| Area | Automated | Visual/device evidence |
|---|---|---|
| Wallpaper layout and shared watch preview | Batch 5 run 47679452401 passed | Photo picker/render screenshot pending |
| Crop geometry and exact target profile | Batch 6 tests added; run pending | Need phone-side image/crop/export validation |
| Gesture anchor invariance | New unit test in FaceCropTest | Touch behavior needs device/emulator interaction |
| Export behavior | Existing crop renderer and exact-size PNG path retained | Verify produced file decodes as 240×286 |
| Other implemented batches | Preset and watch geometry/material runs 47678268713, 47678841310, 47679142638 passed | Physical appearance not verified |
| Health, navigation, Settings | Partial/not complete | Pending |
| Hardware changes | None in visual batches | No watch operations by agent |

# Test matrix — updated 2026-12-06
## Current Zenith execution checkpoint
Batch 4 material renderer source `8d9303f38dcd028c89a4987d20bdc4f74031cee5` passed run `47679142638`: tests, debug assembly, APK signature/alignment, package/SDK/privacy checks and artifact upload succeeded. Batch 5 reworks only wallpaper screen hierarchy while retaining existing crop and exact-target PNG implementation; its exact CI is pending. No real photo picker or export was executed by this agent.

| Area | Automated | Visual/device evidence |
|---|---|---|
| Appearance preset/runtime | Batch 2 repair run 47678268713 passed | Visual comparison pending |
| Watch renderer/geometry | Batch 3 run 47678841310 passed | Actual screenshot/physical resemblance pending |
| Watch material details | Batch 4 run 47679142638 passed | Physical material comparison pending |
| Wallpaper layout | Batch 5 CI pending | Photo picker/editor screenshot pending |
| Crop transform/export | Existing FaceCropTest and FaceLab path retained | Verify 240×286 PNG after user/device UI validation |
| Activity rings/data lifecycle | Not implemented yet | Pending |
| Navigation/Settings/material parity | Partial | Interaction/accessibility/visual checks pending |
| BLE operation isolation | UI callbacks unchanged in batches 1–5 | No physical watch operation |

# Test matrix — updated 2026-12-06
## Current Zenith execution checkpoint
Batch 2 repair run `47678268713` and Batch 3 run `47678841310` completed SUCCESS. Batch 3 exercised `:companion:testDebugUnitTest`, `:companion:assembleDebug`, apksigner, zipalign, SDK/package/label/privacy assertions, artifact upload, and cleanup. Exact run was for source `4852fc5582c1076ce88eeae2959da1d703dcde26`. Batch 4 renderer material refinement and CI are pending. No emulator screenshot, performance profile or physical case comparison has been performed.

| Area | Automated | Visual/device evidence |
|---|---|---|
| Approved appearance preset/runtime | Batch 2 CI 47678268713 passed | Visual comparison pending |
| Shared 240×286 watch renderer | Geometry tests and build passed in 47678841310 | Phone screenshot and physical watch resemblance pending |
| Watch case/strap materials | Changes in Batch 4 | CI and visual rendering pending |
| Wallpaper transform/export | Existing tests retained | Photo picker and exported PNG check pending |
| Activity rings/data lifecycle | Not yet implemented | Pending |
| Glass materials/navigation/controls | Partial, with appearance schema foundation | Visual/interaction parity pending |
| Settings/search/accessibility | Partial baseline | Responsive/TalkBack/reduced-motion review pending |
| BLE operation isolation | Existing safety/policy code untouched by UI batches | No physical operation in this task |

# Test matrix — updated 2026-12-06
## Current Zenith execution checkpoint
Batch 2 appearance foundation: source `7c6e33c863790c0c1eddfa831a1eb855f462e836` failed run `47678029934` only at a new color assertion; repair `1099fbf1069f8af98d43803da7b0f09fb3df811d` passed exact run `47678268713`. Unit test task, debug APK assembly, apksigner verification, zipalign, package/SDK metadata, forbidden permission checks, version extraction, and artifact upload succeeded. Artifact ID `15999916142` (ZIP SHA-256 `e2d24434494d8fc8fba56a2a783efcea4d9ea52b3b43c60f8251dc764e68e974`, not the APK digest). Batch 3 watch renderer geometry tests and CI are pending. No emulator screenshot or physical watch UI validation was performed.

## Master visual implementation checklist
| Area | Automated | Visual/device evidence |
|---|---|---|
| Approved appearance preset schema/runtime | Unit tests pass in 47678268713 | Visual parity pending |
| Shared watch renderer geometry | Tests added in Batch 3 | Batch 3 CI and visual check pending |
| Wallpaper transform/export | Existing tests retained | Phone photo picker interaction/export check pending |
| Activity rings/animation/data mapping | Not yet implemented | Pending |
| Glass surfaces/navigation/controls | Partial baseline; exact preset foundation now present | Visual and interaction comparison pending |
| Settings/search/persistence | Partial baseline | Accessibility/responsive visual review pending |
| Protected BLE operations | Existing codec/policy tests retained | No hardware actions by this visual session |

# Test matrix — 2026-12-05
## Current checkpoint
Latest signed release is v0.4.5/code 10 from source `c11c9a647c59487bf78900e374e5d432836b28bb`. Android run `47488588748` and signed release run `47488588873` passed; the release CI executed 76 annotated JUnit methods plus lint/build and signing, alignment, package/version, permission, and checksum checks. The direct APK is 6,568,246 bytes with SHA-256 `39e18650bca72987743cc98e5a0dd258736da718ccb8bd143e8f10af914f66e6`; certificate SHA-256 remains `d0a899f5b7e0cc246f1fdb50112b1e1e2e34a28ac5a032b68323e555b25e1153`. Release: https://github.com/Batmancpu/brrWatch/releases/tag/v0.4.5. Debug artifact `T700-Companion-v0.4.5-debug-APK` matches module version. DND, daily-summary, alarm-list and raise-to-wake target responses/values remain unverified.

The sedentary-reminder read batch adds eight annotated codec/policy tests; source `e9a4a131c459182afb7707707175fdeb0676cf0b` passed Android run `47490306911`, bringing the total to 84 annotated JUnit methods. Debug APK artifact `T700-Companion-v0.4.5-debug-APK` uploaded. Target response comparison remains pending. The reference query is read-only key 3; no reminder-setting write is included.

The key-8 automatic heart-monitoring configuration query adds eight annotated tests. Source `9e36a97f906370467d86feedff27ae529b8c2b08` passed Android run `47491006726`; the suite now has 92 annotated JUnit methods. Debug artifact `T700-Companion-v0.4.5-debug-APK` (ID `15919694862`) uploaded. Physical response comparison remains pending; the read does not start a measurement.

Latest compiled source c6c6edf723def697babac508687bb869511475b1: GitHub Actions run 47297634054 SUCCESS, debug unit test task (17 annotated tests in source), APK assembly, signature and alignment checks, metadata and artifact upload passed. Artifact 15821739063, debug only. Archive digest d2a160b10126a284e32881e88f591327e1d6dbaf7bb33296fe35f2a0152d728d (ZIP, not APK digest).
Release foundation source ef1522b8038c3920b7a0a8bddec76151f51da884: run 47296712015 SUCCESS for release tests/lint/unsigned assembly, publish skipped. Earlier run 47296338473 failed lint and was repaired. Latest runtime source still requires release-mode validation.
| Area | Automated | Actual device |
|---|---|---|
| Exact names and known service profile | Unit tests | v0.2.0 connection confirmed, latest pending |
| Standard battery/device info | Bounds and allowlist tests | v0.2.0 verified, latest pending |
| Stale scan generation/connection deadline | Unit guards | Pending |
| OTA activity excluded | Allowlist unit tests | No firmware operations performed |
| Time encoder, timezone, DST, leap years | Fixtures | Pending |
| Time ACK validation | Synthetic good/rejected/malformed fixtures | Owner reports successful time sync/ACK; raw ACK fixture not supplied |
| Automatic time-sync gate | Pure tests for preference, exact identity, connection, idle state and one attempt per connection; Actions pending | Automatic sync not physically tested; manual sync is owner-reported successful |
| T700 display profile parser | Physical split response fixture: 240×286, H22/LY726, config 0, algorithm 2 | User-provided response; offline unit test |
| Crop target dimensions | Exact physical 240×286 fallback plus live query dimensions | Offline test; actual photo UI interaction pending |
| Daily activity summary | Exact request vector, seven request-policy cases, six synthetic response decoder cases; Actions run 47482039754 passed | Target response shape observed during fitness-screen use; request and decoded values need physical comparison. One manual request per connection, transient result, no history sync |
| Alarm-list read | Exact APK request vector, bounded 5-byte-record decoder, impossible-date and leap-year coverage, 4 policy tests and 7 decoder tests; Actions run 47483802619 passed | No target alarm-list request/response observed. One explicit read per connection; create/edit/delete unavailable; repeat mask semantics pending |
| Raise-to-wake settings read | Exact APK request `CD00051A01070000`, strict five-byte settings decoder, fragment reassembly, 4 policy tests and 6 codec tests; Actions run 47485538781 passed | No key-7 response observed from T700; compare enabled state and schedule against watch. Read-only, no toggle/write |
| Do Not Disturb settings read | Exact APK request `CD00051A01090000`; strict key-aware five-byte schedule decoder; key isolation, fragmentation and bounds tests; run 47487648171 passed (76 tests) | No key-9 response observed from T700; compare enabled state and schedule against watch. Read-only, no toggle/write |
| Sedentary reminder settings read | Exact APK key-3 request vector; strict eight-byte decoder, fragment reassembly, field-bound checks and one-read policy; 8 new annotated tests, run 47490306911 passed (84 total) | No key-3 response observed from T700. One explicit read per connection; interval units and repeat-mask semantics remain unknown; no write |
| Automatic heart-rate monitoring settings | Exact key-8 request vector; strict eight-byte decoder, reassembly, switch/time bounds and one-read policy; 8 new tests, run 47491006726 passed (92 total) | Target reply not observed. Read configuration only; frequency unit unknown; spot measurement and setting writes are not included |
| Watch/Wallpaper/Diagnostics navigation and header report copy | Debug Actions run 47356949220 passed; no Compose UI harness | OPPO screen-size, bottom-nav, rotation and picker-return checks pending |
| GATT read/write/descriptor lifecycle | Compiles; no integration simulator yet | Pending |
| Notifications, calls, health, watch-face transfer | Not implemented | Pending |
| Permission audit | Debug compiled manifest no INTERNET/no listener | Android 15 Play Protect acceptance pending |
| Earbud isolation | Exact-name tests and source review | Actual audio playback test pending |
| Signing identity | Permanent certificate pinned; signed v0.4.2 verified | Owner confirmed private backup |
## Minimal watch test
Keep earbuds playing; launch companion, grant Nearby Devices only, scan, select exact T700, connect, and compare manufacturer/firmware/hardware/model and battery. With automatic time sync OFF, the manual one-shot remains available after UART observation. To validate DND or sedentary reminder, enable temporary UART observation, tap the relevant **Read … once** button, compare the displayed state with the watch, and stop if the read times out or values differ. These are read-only queries; no setting is changed. Keep candidate reads to one tap each per connection, then disconnect. Raw capture remains optional. Never disable Play Protect.


### Verified first production release — v0.4.0
Source e54097139aa497f1be546a3b77b32ddba159ec32; debug run 47299335984 and signed release run 47299335977 both SUCCESS. Release tests, lint, assembly, signature, alignment, package/version and pinned fingerprint checks passed. Publish job 144927522418 succeeded. Public non-draft non-prerelease v0.4.0 points to exact source; versionCode 5, APK 6519038 bytes, SHA256 69326fa60cca8da9e7296d3a7b3111d0fae7e5911a4830a47fbf4ed932376783, certificate SHA256 d0a899f5b7e0cc246f1fdb50112b1e1e2e34a28ac5a032b68323e555b25e1153. Release https://github.com/Batmancpu/Bluetooth-Devicefier/releases/tag/v0.4.0. Owner confirmed private backup and configured credentials. No secret values committed. Hardware time sync and full feature parity are not yet verified; next step is physical explicit time test, then other protocol groups. Existing debug installation may need uninstall before production install.


### 2026-12-04 — physical time sync and offline face editor
Owner reports time sync works on T700Pro Max; screenshot shows connected LY716/V09708/01/MI RC, battery 70%, ACK received, 14 UART events. Owner photos establish rounded-rectangle watch shape, not pixel resolution. ZIP link was a filename presented as HTTPS and no actual ZIP attachment was retrievable; screenshot evidence only. Fix bounds-only image decoder false failure, bounded orientation-aware decode on API 28+, gesture/slider crop preview and matching local PNG export, temporary vector app icon, copyable privacy-aware diagnostic JSON, dynamic actual version and accurate time status. Retail listings suggest 240x285 but other variants 240x286/296; use 240x285 labeled preview estimate only. Original APK's read-only dial-info query (group 0x20 key 0x02) is identified but not enabled yet; exact device reply/framing needs validation. No new BLE commands, firmware writes, OTA, face upload, or permissions. First signed v0.4.1/code6 candidate. CI and publication pending.


### v0.4.1 verified, v0.4.2 display metadata candidate
v0.4.1 released from 79572498835f51f8b488f95d7800f3afe65e0947, debug 47304496269 and signed 47304496277 passed; APK SHA256 0c61ea6621d899c6cdf8a75fae6b535c49e8844b0fc15409eb207cae8be652f5, permanent certificate unchanged. v0.4.2 adds explicit identity-gated read-only dial-info query CD00052001020000; reference SendData.getDialClockInfo/getReadDialValue/getNoValueProtocol and BaseReceiveData.setDialUpdateInfo/parseDialInfo prove normal display query, big-endian dimensions at payload bytes 2..5 (NumberUtils.bytesToShort). No paired/firmware/update commands, no response write, no retries. Strict matching frame and bounded reassembly/metadata length checks; only dimensions in accepted 64..640 range affect local crop, no upload. Test fixtures synthetic; device-specific reply pending. User can tap Read watch display dimensions after connecting/subscribing, then copy diagnostics. CI/publication pending.


### v0.4.2 verified publication
Source 42b28c1fa21d25b1b0c38d0e7fd336116cb7f824; debug run 47305100695 and signed run 47305100882 both SUCCESS. Publish job 144947100793 passed permanent certificate verification/package version 7, public nonprerelease v0.4.2; APK 6535478 bytes, SHA256 99340855b1532f08513c5bf24aa079df054109cd2a5af3fbdcb467d81555c124. 22 annotated test cases; release lint passed. Physical display metadata response and real photo picker/crop validation pending. Owner should connect, opt in to UART observation, request display dimensions once, test photo selection/crop, copy diagnostics and paste privately. No firmware or face upload. https://github.com/Batmancpu/Bluetooth-Devicefier/releases/tag/v0.4.2


### 2026-12-04 — offline dial transfer encoder batch
Added synthetic coverage for config-bit chunk selection, one-based sequence, big-endian additive checksums, finish length/sum fields and invalid bounds. No BLE execution path exists. CI result is pending; do not count this batch as compiled until its matching Actions run succeeds. Physical transfer remains untested and disabled.


### 2026-12-04 — config-specific frame bounds correction
The prior offline frame batch passed Actions run `47375243757`. The current correction adds accepted/rejected boundary cases for config-selected chunk sizes; its build and tests are pending. No BLE or physical transfer test is appropriate until the target package/status path is confirmed.


### 2026-12-04 — physical crop target
The crop geometry tests now use the watch-reported 240×286 profile and cover the exact fallback rectangle. Current annotated JUnit total after this addition: 37. Matching Actions run is pending; no physical app interaction was performed.


### 2026-12-04 — synthetic display protocol fixture
The parser's public unit test now generates a synthetic frame instead of embedding the owner's raw watch notifications. It continues to cover the split boundary, command identity, dimensions and malformed lengths/models. Current total remains 37 annotated JUnit tests. CI is pending; no hardware operation was performed.


### Batch 7 ring math

Added unit coverage for null/invalid inputs, zero/partial/full progress, exact over-goal percentage with bounded rendering, and `Long.MAX_VALUE` overflow safety. The UI remains track-only while goals are unset. Exact Actions run `47750732203` passed; this does not constitute device rendering or decoded-value validation.


### Batch 8 animation policy

Policy tests cover fresh-session stagger, later unstaggered retarget, Reduce Motion zero-duration behavior, and delay bounds. Composition lifecycle saves per-ring progress and starts no effects when values are stable. Exact Actions run `47751520213` passed. No emulator/device motion capture.


### Batch 9 health goals/freshness

Tests validate blank/unset goals, exact km-to-meter conversion, and rejection of zero, negative, malformed/scientific notation, excessive precision and out-of-range values. Receipt timestamp capture/reset follows the current one-shot summary lifecycle; UI shows actual receipt time and current-connection-only scope. Ring and number animations share timing policy and stop on foreground loss. Exact Actions run `47752689468` passed. Accessibility/device persistence not manually exercised.


### Batch 10 glass/control checks

Added minimum touch-target contract test. Existing unit tests plus app workflow will compile/test custom controls, validate manifest/package and upload debug APK. Static source review covers API-tier gating, local-only display-layer use, preset effect inputs, switch role/enabled semantics, and Reduced Motion path. Exact Actions run `47753925157` passed; no visual/emulator reference comparison or interaction test claimed.


### Batch 11 dock gesture

`DockGesturePolicyTest` covers negative/overflow drag coordinates, intermediate position, nearest valid destination, ties, single-tab and empty-count handling. UI keeps tab selection semantics and delays navigation until gesture release; cancellation does not invoke selection. Exact run `47755594501` passed after three compile repairs; no device gesture capture.


### Batch 12 header and back state

`PhoneHeaderScrollPolicyTest` covers rest, midpoint, fade bound, overscroll and reduced motion. Shared header compiles with the existing BackHandler and SaveableStateProvider page scroll state. Exact run `47756429116` passed. System predictive-back, TalkBack during crossfade, narrow screen screenshot and device scroll checks were not performed.


### Batch 13 Settings/contextual UI

`PhoneSettingsSearchTest` covers empty and whitespace search, case-insensitive multi-token matching, contextual Activity group terms, appearance reset terms, and rejection of unrelated capabilities. Source checks confirm the Activity row routes to the existing Health tab; appearance reset invokes only app appearance preference setters and explicitly preserves activity goals/watch settings. Exact run `47757208551` passed. Device accessibility, keyboard, narrow screen and dialog screenshots unverified.


### Batch 14 Dashboard/diagnostics

`DashboardSummaryPolicyTest` verifies time-sync text for disabled/not-attempted, enabled/not-attempted, pending, ACK requiring manual display check, rejection, and unknown acceptance. Source review confirms the dashboard renderer disclaimer, only reported identity fields, separate connection/battery/time sync, current summary/local wallpaper labels, and synthetic preview UI has no phone or watch action path. Exact run `47757942809` passed. No hardware state or physical clock-display verification performed.


### Batch 15 full regression

Static audit checked package/version and release verifier, permission allowlist, absence of notification listener/Internet capabilities, protected endpoint allowlists, existing connection safety tests, and wallpaper-local-only paths. Dashboard status uses responsive width under 380dp and exposes ProgressBarRangeInfo for valid battery values only; no range is emitted when unavailable/out-of-range. Exact run `47758588063` passed. Android device, TalkBack, visual mode comparison, gestures, memory and frame profiling remain device/tool-limited.


### Batch 16 signed production release gate (preflight)

Candidate v0.4.9/code 14. Preflight passed on version-prep SHA eea7c2d5d430e9f273803ba190a157926b7c6e38: Android 47759205527 SUCCESS and release 47759205516 SUCCESS (tests, lint, release assembly; publishing skipped). Final release-trigger SHA must pass exact signed workflow. Verify pinned certificate, package/version/SDK, alignment, permission allowlist, SHA-256, release tag and public APK asset. Final publication pending. Physical watch/UI checks remain unavailable.


### Batch 16 final signed release verification

Exact release SHA db43976f00f81ee7b26c544feae875960049824c; workflow 47759626220 success (build and publish). Release unit tests, lint, production assembly passed. Signing job verified the established certificate d0a899f5b7e0cc246f1fdb50112b1e1e2e34a28ac5a032b68323e555b25e1153, package io.github.batmancpu.watchcompanion, version 0.4.9/code 14, min SDK 26, target SDK 35, alignment, permission allowlist, no Internet or notification listener, and monotonic version code. Public GitHub Release https://github.com/Batmancpu/brrWatch/releases/tag/v0.4.9 is non-draft/non-prerelease with APK, SHA-256, and version-code assets. APK SHA-256 c636e8433999d77b2989c5d9cad34063833eee9ba9858619b1da79ad16c89776; physical device/TalkBack/screenshots remain unverified.
