# OTP Authentication App (Jetpack Compose)

This project implements a **passwordless email + OTP authentication flow** using modern Android architecture.

---

## 🚀 Features

- Email based login
- Locally generated 6-digit OTP
- OTP expiry (60 seconds)
- Maximum 3 attempts per OTP
- Resend OTP invalidates previous OTP
- Session screen with live login timer
- Logout support
- Timber SDK integrated for logging analytics events

---

## 🧠 Architecture

The app follows **MVVM (Model-View-ViewModel)** with **state-driven UI**.

### UI Layer (Jetpack Compose)
Screens update based on `AuthState` from the ViewModel:
- `EmailEntry` → Login Screen
- `OtpEntry` → OTP Screen
- `Session` → Logged-in Screen

### ViewModel
`AuthViewModel` manages:
- OTP generation
- OTP validation
- Session state
- Navigation via UI state

### Data Layer
`OtpManager` handles:
- OTP storage using `MutableMap<String, OtpData>`
- Expiry time calculation
- Attempt tracking

---

## ⏳ OTP Logic

- OTP is valid for **60 seconds**
- Each OTP has **3 attempts**
- Generating a new OTP:
  - Invalidates old OTP
  - Resets attempts

---

## 📦 Data Structures Used

| Structure | Purpose |
|----------|---------|
| `MutableMap<String, OtpData>` | Stores OTP per email |
| `data class OtpData` | Holds code, expiry, attempts |
| `sealed class AuthState` | Controls navigation state |

---

## 📊 External SDK Integration

**Timber** is used for logging:
- OTP generated
- OTP validation success
- OTP validation failure
- Logout event

---

## 🛠 Tech Stack

- Kotlin
- Jetpack Compose
- ViewModel + StateFlow
- Coroutines
- Timber Logging

---

## ▶️ How to Run

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle
4. Run on emulator or physical device

No backend or API keys required.

---

## 🤖 GPT Usage Disclosure

GPT was used as a learning aid for:
- Understanding Compose state management
- Structuring MVVM architecture
- Debugging Gradle issues

All logic and flow were implemented with understanding and manual adjustments.

---

## 📱 APK

A signed APK is included in the repository releases .

---
