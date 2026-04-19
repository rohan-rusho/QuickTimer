# QuickTimer - Precision Timing App

QuickTimer is a premium Android application designed for high-accuracy timing with a clean, card-based UI. It features persistent background timing, robust history management, and a custom theme focused on clarity and ease of use.

## Features

- **Premium Design**: Light Ash Green theme (#F1F8E9) with high-contrast accents and Material 3 components.
- **Persistent Timing**: Uses a Foreground Service (`TimerService`) to ensure countdowns continue accurately even when the app is in the background.
- **Overtime Tracking**: Once a timer reaches zero, it continues as an overtime counter, showing you exactly how much time has passed since completion.
- **Custom Alerts**: Integrated sound and haptic feedback alerts (configurable in Settings).
- **History Management**: Automatically archives stopped and completed timers for later review.
- **Quick Start**: Library of custom timers for one-tap session starts.
- **Splash Screen**: Professional branded entry point.

## Screenshots

<p align="center">
  <img src="app/SS/Screenshot_20260420_001924.png" width="30%" />
  <img src="app/SS/Screenshot_20260420_001927.png" width="30%" />
  <img src="app/SS/Screenshot_20260420_001937.png" width="30%" />
</p>

<p align="center">
  <img src="app/SS/Screenshot_20260420_001956.png" width="30%" />
  <img src="app/SS/Screenshot_20260420_002001.png" width="30%" />
  <img src="app/SS/Screenshot_20260420_002032.png" width="30%" />
</p>

<p align="center">
  <img src="app/SS/Screenshot_20260420_002036.png" width="30%" />
  <img src="app/SS/Screenshot_20260420_002040.png" width="30%" />
  <img src="app/SS/Screenshot_20260420_002043.png" width="30%" />
</p>

## Technical Details

- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room Persistence Library
- **Navigation**: Jetpack Navigation Component
- **Background**: Foreground Service for real-time countdown updates
- **Language**: Kotlin 2.1.0+
- **Minimum SDK**: 24+

## UI Conventions

- **Primary Green**: #2E7D32
- **Danger Red**: #D32F2F
- **Background**: #F1F8E9
- **Stroked Cards**: 24dp corner radius with 1dp border.
