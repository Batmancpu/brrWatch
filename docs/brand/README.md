# brrWatch visual identity

The owner-approved Liquid Glass activity-ring clock is the primary brand artwork. The transparent 512 × 512 lossless WebP preserves the approved rendered artwork with the white exterior removed; use the same color mark in light and dark mode. Do not redraw or substitute the rings, colors, glass lighting, or hands without explicit owner approval.

- `icon-color.webp`: transparent primary raster artwork (also embedded in the Android app).
- `icon-color.svg`: portable SVG wrapper containing the same raster; **not** a true editable vector trace. SVG embedding support varies by renderer.
- `icon-black.svg` / `icon-white.svg`: genuine scalable simplified monochrome marks for light/dark surfaces. The vector hands use exact 8:55 angles (330° / 267.5° clockwise from 12).
- Android: legacy launcher fallback, adaptive icon with dark background and safe-zone inset, and Android 13+ themed monochrome layer; user launcher controls whether themed icons appear. In-app About uses the same transparent primary color asset in both themes.

This identity is app-side only. Do not send it to the physical watch or change firmware, watch faces, BLE, or permissions.
