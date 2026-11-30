---
name: "MyCheva Design System"
description: "Modern, friendly, and energetic Material 3 light-mode design system for MyCheva, the official companion app of the Chevalier Lab university tech community."
---

## Overview

MyCheva is designed for university tech community members at Chevalier Lab. The visual language blends a warm, approachable community energy with crisp, structured utility. Built on a **Material 3** foundation with generous whitespace, soft rounded containers (16px–24px), and subtle ambient elevation, the interface keeps daily workflows—scanning QR attendance, checking schedules, tracking division roadmaps, reading announcements, and discussing in the forum—fast, scannable, and inviting in Indonesian.

## Colors

The palette centers on Chevalier Lab's signature warm orange (`#EF8619`) paired with soft cream tints (`#FEF9EE`), deep espresso text (`#401A0A`), and clean neutral surfaces (`#FFFFFF` to `#212121`). Accessible deep orange (`#914D00`) handles high-contrast text and filled primary actions with white labels, while `#EF8619` shines as the vibrant `primary-container` and brand accent.

```yaml
colors:
  cheva-orange: "#EF8619"
  cheva-cream: "#FEF9EE"
  cheva-espresso: "#401A0A"
  neutral-white: "#FFFFFF"
  neutral-dark: "#212121"
  light:
    primary: "#914D00"
    on-primary: "#FFFFFF"
    primary-container: "#EF8619"
    on-primary-container: "#401A0A"
    secondary: "#83532B"
    on-secondary: "#FFFFFF"
    secondary-container: "#FFE0C7"
    on-secondary-container: "#401A0A"
    tertiary: "#006494"
    on-tertiary: "#FFFFFF"
    tertiary-container: "#CAE6FF"
    on-tertiary-container: "#001E30"
    error: "#BF0715"
    on-error: "#FFFFFF"
    error-container: "#FFDAD6"
    on-error-container: "#93000B"
    success: "#006E2D"
    on-success: "#FFFFFF"
    success-container: "#C5FFC8"
    on-success-container: "#002109"
    info: "#006398"
    on-info: "#FFFFFF"
    info-container: "#CCE5FF"
    on-info-container: "#001D31"
    warning: "#904D00"
    on-warning: "#FFFFFF"
    warning-container: "#FFDCC3"
    on-warning-container: "#2F1500"
    background: "#FFFFFF"
    on-background: "#212121"
    surface: "#FFFFFF"
    surface-dim: "#F3ECE6"
    surface-bright: "#FFFFFF"
    surface-container-lowest: "#FFFFFF"
    surface-container-low: "#FEF9EE"
    surface-container: "#FFF3E4"
    surface-container-high: "#FCEAD6"
    surface-container-highest: "#F5DEC7"
    on-surface: "#212121"
    surface-variant: "#F9E5D2"
    on-surface-variant: "#554335"
    outline: "#897363"
    outline-variant: "#E3CFC0"
    inverse-surface: "#312822"
    inverse-on-surface: "#FEF9EE"
    inverse-primary: "#FFB77E"
    shadow: "#401A0A"
    scrim: "#212121"
```

## Typography

**Poppins** (Regular 400, Medium 500, SemiBold 600, Bold 700) is used across headlines, UI labels, and body copy for a friendly, geometric, and legible mobile reading experience. **JetBrains Mono** supports student IDs (NIM), timestamps, and technical codes.

```yaml
typography:
  display-md:
    fontFamily: "Poppins"
    fontSize: 36px
    fontWeight: 700
    lineHeight: 44px
    letterSpacing: -0.5px
  display-md-mobile:
    fontFamily: "Poppins"
    fontSize: 28px
    fontWeight: 700
    lineHeight: 36px
    letterSpacing: -0.25px
  headline-lg:
    fontFamily: "Poppins"
    fontSize: 24px
    fontWeight: 700
    lineHeight: 32px
    letterSpacing: -0.25px
  headline-md:
    fontFamily: "Poppins"
    fontSize: 20px
    fontWeight: 600
    lineHeight: 28px
    letterSpacing: -0.15px
  title-lg:
    fontFamily: "Poppins"
    fontSize: 18px
    fontWeight: 600
    lineHeight: 24px
    letterSpacing: 0px
  title-md:
    fontFamily: "Poppins"
    fontSize: 16px
    fontWeight: 600
    lineHeight: 22px
    letterSpacing: 0px
  body-lg:
    fontFamily: "Poppins"
    fontSize: 16px
    fontWeight: 400
    lineHeight: 24px
    letterSpacing: 0px
  body-md:
    fontFamily: "Poppins"
    fontSize: 14px
    fontWeight: 400
    lineHeight: 20px
    letterSpacing: 0.1px
  body-sm:
    fontFamily: "Poppins"
    fontSize: 12px
    fontWeight: 400
    lineHeight: 16px
    letterSpacing: 0.2px
  label-lg:
    fontFamily: "Poppins"
    fontSize: 14px
    fontWeight: 600
    lineHeight: 20px
    letterSpacing: 0.1px
  label-md:
    fontFamily: "Poppins"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 16px
    letterSpacing: 0.25px
  label-sm:
    fontFamily: "Poppins"
    fontSize: 11px
    fontWeight: 500
    lineHeight: 14px
    letterSpacing: 0.3px
  mono-sm:
    fontFamily: "JetBrains Mono"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 16px
    letterSpacing: 0px
```

## Layout & Spacing

Mobile-first **Fluid Grid** targeting `390x844` portrait viewports for iOS and Android. Horizontal page margins stay at `20px` (`gutter-page`), with `12px` to `16px` gaps between cards and `24px` between major sections. All interactive touch targets (buttons, icon buttons, list rows, bottom navigation items) maintain a minimum `48px` height/hit area.

```yaml
spacing:
  gutter-xs: 4px
  gutter-sm: 8px
  gutter-md: 12px
  gutter-lg: 16px
  gutter-xl: 24px
  page-margin: 20px
  section: 32px
```

## Elevation & Depth

Hierarchy relies on **tonal surface stepping** (`surface` `#FFFFFF` → `surface-container-low` `#FEF9EE` → `surface-container` `#FFF3E4`) paired with **soft ambient shadows** tinted with warm espresso (`#401A0A` at 6%–10% opacity) rather than heavy gray drop shadows. Hairline borders (`outline-variant` `#E3CFC0`) are reserved for outlined inputs, secondary buttons, and subtle dividers.

## Shapes

Friendly **Material 3 rounded geometry**: `16px` (`lg`) for standard cards, inputs, and buttons; `24px` (`xl`) for featured hero cards, bottom sheets, and modals; and `9999px` (`full`) for pills, status chips, avatars, and floating action buttons.

```yaml
rounded:
  sm: 8px
  DEFAULT: 12px
  md: 16px
  lg: 20px
  xl: 24px
  full: 9999px
```

## Motion & Micro-interaction

Interactions feel crisp and responsive. Button presses and chip toggles settle in `120ms`, while bottom sheets and detail transitions enter with a decelerating Material 3 curve (`250ms`) and exit cleanly (`180ms`). Only `transform`, `opacity`, and color properties are animated.

```yaml
motion:
  state-change:
    duration: 120ms
    delay: 0ms
    timingFunction: ease-out
  surface-enter:
    duration: 250ms
    delay: 0ms
    timingFunction: cubic-bezier(0.2, 0, 0, 1)
  surface-exit:
    duration: 180ms
    delay: 0ms
    timingFunction: cubic-bezier(0.3, 0, 1, 1)
```

## Voice & Content Strategy

All UI copy is written in **Indonesian** with a warm, collaborative, campus-tech tone—friendly without being slangy.

- **Capitalisation**: Sentence case for headings, buttons, and labels (e.g., *"Acara minggu ini"*, *"Simpan perubahan"*).
- **Action Labels**: Clear verb-led phrases (*"Masuk"*, *"Kirim tautan reset"*, *"Coba lagi"*, *"Kirim balasan"*).
- **Greetings & Personalization**: Time-based greetings (*"Selamat pagi, Raka"*, *"Selamat siang, Raka"*, *"Selamat malam, Raka"*).
- **Dates & Times**: Indonesian format (`Senin, 30 Nov 2026`, `19:00 WIB`, relative timestamps like `12 mnt lalu`).
- **Empty & Error States**: Empathetic, concise explanation paired with a clear recovery button (*"Coba lagi"*, *"Kembali ke beranda"*).

## Components

Component implementations live as individual HTML sticker sheet files in
`components/`. Each file contains the canonical, styled HTML components with
`<!-- COMPONENT: name -->` comment markers. Read each file before use.

- **Button** → `@components/button.html` — `button-primary`, `button-icon`, `button-with-icon`
- **Card** → `@components/card.html` — `card-elevated`, `card-action`, `card-interactive`, `card-interactive-2`
- **Chip** → `@components/chip.html` — `chip-action`, `chip-input`, `chip-with-icon`
- **Input Field** → `@components/input-field.html` — `input-field-text`, `input-field-icon`
- **Modal** → `@components/modal.html` — `modal-standard`, `modal-alert`, `modal-drawer`
