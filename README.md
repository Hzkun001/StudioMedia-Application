# 📱 Smart Media

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=for-the-badge&logo=kotlin)
![Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpack-compose)
![Material3](https://img.shields.io/badge/Design-Material%203-757575?style=for-the-badge&logo=material-design)

**Smart Media** is a comprehensive Android multimedia application designed to demonstrate advanced capabilities in audio processing, video playback, and image manipulation. Built entirely with **Jetpack Compose**, this project showcases a modern, high-fidelity user interface featuring **Glassmorphism**, animated gradients, and fluid gesture interactions.

---

## 📖 Table of Contents
- [Overview](#-overview)
- [Key Features](#-key-features)
- [UI & Design System](#-ui--design-system)
- [Tech Stack](#-tech-stack)
- [Installation](#-installation)
- [Permissions](#-permissions)
- [Screenshots](#-screenshots)

---

## 🚀 Overview

In the era of modern mobile development, handling multimedia efficiently while maintaining a smooth 60fps UI is crucial. **Smart Media** serves as a robust implementation of Android's multimedia APIs. It moves beyond simple playback, integrating gesture controls (pinch-to-zoom), state preservation, and efficient bitmap handling to prevent common crashes like `TransactionTooLargeException`.

The app is structured around a central dashboard that provides quick access to three core modules: Audio, Video, and Camera/Gallery.

---

## ✨ Key Features

### 1. 🎥 Advanced Video Player
- **Engine:** Powered by **AndroidX Media3 (ExoPlayer)** for robust playback.
- **Gesture Control:** Implements `detectTransformGestures` allowing users to **pinch-to-zoom** and pan across the video surface in real-time.
- **Modes:** Seamless switching between standard view and **Fullscreen** mode.
- **URI Handling:** dynamically loads video content from device storage via `ActivityResultContracts`.

### 2. 📸 Camera & Smart Gallery
- **Dual Input:** Capture images directly via the Camera or pick from the System Gallery.
- **State Management:** Custom `Saver` implementation to efficiently handle `Bitmap` objects across configuration changes without crashing the app.
- **Interactive Preview:** Images can be zoomed and panned immediately after capture.
- **Storage Integration:** Saves captured media directly to the device's `Pictures/MMStudio` directory using the **MediaStore API** (Scoped Storage compliant).

### 3. 🎙️ Audio Hub (Recorder & Player)
- **Recording:** Captures high-quality audio input from the microphone.
- **Playback:** Integrated audio player for reviewing recordings or playing music files.
- **Visual Feedback:** UI indicators for recording states.

---

## 🎨 UI & Design System

Smart Media distinguishes itself with a highly polished **Material 3** theme customized with a unique visual identity:

- **Glassmorphism:** Custom `GlassSurface` and `GlassClickable` composables using `RenderEffect.createBlurEffect` (Android 12+) with graceful fallbacks for older versions.
- **Animated Gradients:** The home screen features a living, breathing background gradient that shifts colors over time using `infiniteRepeatable` animations.
- **Micro-Interactions:** Buttons and cards feature scale animations (`animateFloatAsState`) upon touch, providing tactile feedback.
- **Typography:** Uses **Google Fonts (Poppins)** for a clean, modern aesthetic.

---

## 🛠 Tech Stack

*   **Language:** Kotlin
*   **UI Toolkit:** Jetpack Compose (Material 3)
*   **Navigation:** Navigation Compose
*   **Media Engine:** AndroidX Media3 (ExoPlayer)
*   **Image Loading:** Coil (via dependency) & Native Bitmap decoding
*   **Asynchronous:** Kotlin Coroutines & Flow
*   **System APIs:**
    *   `MediaStore` (File operations)
    *   `ActivityResultContracts` (Permissions & Content Picking)
    *   `RenderEffect` (Graphics blur)

---

## 📦 Installation

1.  **Clone the repository**
    ```bash
    git clone https://github.com/username/P8Multimedia.git
    ```
2.  **Open in Android Studio**
    *   Ensure you are using the latest version (Koala/Ladybug/Meerkat).
3.  **Sync Gradle**
    *   Wait for dependencies to download.
4.  **Run on Device**
    *   Minimum SDK: 24 (Recommended for full features: SDK 31+ for Blur effects).

---

## 🔒 Permissions

The app requests the following runtime permissions:

*   `CAMERA`: To capture photos.
*   `RECORD_AUDIO`: To use the microphone.
*   `READ_MEDIA_IMAGES` / `READ_EXTERNAL_STORAGE`: To load gallery items.
*   `WRITE_EXTERNAL_STORAGE` (SDK < 29): To save images.

---

## 📸 Screenshots

|                                                           Home Dashboard                                                            |                                                            Video Player                                                             |                                                           Camera Preview                                                            |
|:-----------------------------------------------------------------------------------------------------------------------------------:|:-----------------------------------------------------------------------------------------------------------------------------------:|:-----------------------------------------------------------------------------------------------------------------------------------:|
| <img width="720" height="1080" alt="Image" src="https://github.com/user-attachments/assets/7a06a08f-49dc-468c-89f8-029a18334bbd" /> | <img width="720" height="1080" alt="Image" src="https://github.com/user-attachments/assets/47a60487-ebe5-49aa-b284-7f88b61472eb" /> | <img width="720" height="1080" alt="Image" src="https://github.com/user-attachments/assets/463fec6b-fa3e-4ec4-a9c9-573adf3f369f" /> |
|                                                   *Glassmorphism UI & Animations*                                                   |                                                      *Zoomable Video Surface*                                                       |                                                     *Interactive Image Capture*                                                     |

---

<p align="center">
  Created with ❤️ by <b>Akhmad Hafidz Ardianto</b><br>
  Mobile Programming • UIN Antasari
</p>
