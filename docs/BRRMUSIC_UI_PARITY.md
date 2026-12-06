# brrMusic UI behavior contract — Android companion

Source: Batmancpu/brrMusic main at 20be225bed5f188312915fe7a1449d3312e8b338, GUIDELINES.md and CLAUDE.md. The owner requests A–Z UI parity in behavior, not music-specific features. All effects belong to the Android app, never the watch. Do not blindly copy GPL-3.0 integration or upgrade Compose/Kotlin merely for parity; verify licensing and API compatibility before adopting source. Use original compatible implementation where necessary.

| Reference component / rule | brrWatch mapping | Status at v0.4.8 |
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


## 2026-12-06 source-to-destination audit (brrMusic main 20be225bed5f188312915fe7a1449d3312e8b338)

**Reference license / transfer decision:** Reference repo has GPL-3.0; brrWatch root has no LICENSE. No implementation code or reference dependency was copied. Entries below classify existing brrWatch behavior only; future visual components will be independently authored from the approved spec.

| Reference implementation | Current brrWatch destination | Classification / evidence | Remaining work |
|---|---|---|---|
| `ui/components/LiquidGlass.kt`, backdrop renderer | `BRLiquidUi.kt:GlassPanel`; `PhoneBackdrop.kt` | Already present but partial: Compose gradient panels; app-local GPU backdrop recording and blur/lens sampling currently feed the bottom bar only. | Apply a coherent sampled material system to applicable surfaces, preserve API/performance fallback and exact preset settings. |
| `FloatingBottomBar.kt`; `floatingtabbar/FloatingTabBar.kt`, `GlassSelectionPill.kt`, `RubberStretch.kt` | `BRLiquidUi.kt:GlassTabBar` | Compatibly adapted, partial: spring-offset selection, four tabs and semantics; no reference drag/stretch/optical lens behavior. | Refine material geometry/motion, tap/drag/cancel and state; isolated from BLE. |
| `FrostedTopBar.kt`, `TopFadeBlur.kt`, `BottomFadeScrim.kt` | `PhoneFrostedHeader`; screen scroll container in `CompanionActivity.kt` | New/partial: independent floating title/back/report controls and opacity fade; no actual edge blur or robust inset/content fade. | Finish headers, system insets and content-edge fades. |
| `GlassJelly.kt` | `Modifier.elasticPress` in `BRLiquidUi.kt` | New/partial: scales on press; does not follow drag or deform a sampled surface. | Add bounded, interruptible, reduced-motion-aware feedback to selected controls. |
| `IosSwitch.kt`; `IosSlider.kt`; `GlassSegmentedControl.kt` | `GlassSwitch`, `PhoneCropSlider`, `PhoneAppearanceSegments` in `BRLiquidUi.kt` | Thin adapter/partial: delegates semantics and input to Material switch/slider; segmented appearance selector is separate Compose UI. | Improve coherent geometry/material while retaining accessible Material semantics or equivalent. |
| `SettingsGroup`, `SettingsRow`, `SettingsSubRow`, `SearchField`, `SettingsPageTitle` families | `SettingsTab`, `PhoneSettingsRow`, `PhoneSettingsEntry` in `CompanionActivity.kt` and `BRLiquidUi.kt` | New/partial: grouped card rows and tokenless text search; not full reusable architecture or source-level parity. | Shared groups/rows, robust filtered subpages, state/scroll restore. |
| `LiquidGlassThumb`, `IosMenu`, `GlassSearchBar`, `SquirclePillShape`, haptics/icons and other dialog/menu/fade families | applicable Compose app controls | Not yet audited/implemented to final parity; no reference source transferred. | Continue inventory against UI scope and record source/destination paths and limitations. |

The brrWatch baseline was inspected from `main=8dd4439a569b046b75ddde68db32ab7850e516a2`; latest UI release source was `9c3d37bbef243d601094f7e976217881bcc3e151`. The exact design source and repo-wide material dependencies must be re-read before relevant implementation changes. Visual equivalence, device rendering, accessibility/performance measurements, and physical acceptance remain unverified.
