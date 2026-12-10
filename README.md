# 🚀 ML Explorer

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android Platform" />
  <img src="https://img.shields.io/badge/Language-Java_11-007396?style=for-the-badge&logo=java&logoColor=white" alt="Java 11" />
  <img src="https://img.shields.io/badge/Min_SDK-24_(Android_7.0)-blue?style=for-the-badge" alt="Min SDK 24" />
  <img src="https://img.shields.io/badge/Target_SDK-37-orange?style=for-the-badge" alt="Target SDK 37" />
  <img src="https://img.shields.io/badge/UI-Material_Design_&_XML-7B1FA2?style=for-the-badge&logo=materialdesign&logoColor=white" alt="Material Design" />
</p>

---

## 📌 Overview

**ML Explorer** is a native Android application built with **Java** and modern **Android XML / Material Components**. It currently provides a robust, complete authentication engine supporting account creation, credential validation, password recovery, persistent local session management, and a personalized user dashboard.

---

## ✨ Features

- 📱 **Interactive Landing Screen**: Clean welcome screen guiding users directly into the onboarding flow.
- 📝 **Account Registration**: Complete registration flow with validation:
  - Non-empty field checks
  - Email format verification (`Patterns.EMAIL_ADDRESS`)
  - Minimum password length requirement (6+ characters)
  - Password confirmation verification
- 🔐 **Secure Login System**: Instant authentication checking credentials stored locally.
- 🔑 **Password Reset & Recovery**: Two-stage account recovery matching registered email to allow secure password updates.
- 👤 **Personalized Dashboard**: Authenticated user home screen displaying custom greetings and account controls.
- 🚪 **Session Management & Logout**: Smooth activity stack clearing (`FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK`) on login and logout.
- 💾 **Local Data Persistence**: High-performance local storage powered by Android `SharedPreferences`.

---

## 📱 App Navigation Flow

```
                      ┌───────────────────┐
                      │    MainActivity   │
                      │ (Landing/Welcome) │
                      └─────────┬─────────┘
                                │ "Get Started"
                                ▼
 ┌─────────────────────────────────────────────────────────────┐
 │                        LoginActivity                        │
 └───────┬──────────────────────┬──────────────────────┬───────┘
         │                      │                      │
         │ "Register"           │ "Forgot Password?"   │ Successful Login
         ▼                      ▼                      ▼
┌──────────────────┐  ┌────────────────────┐  ┌──────────────────┐
│ RegisterActivity │  │  ForgotPassword    │  │ DashboardActivity│
│ (Create Account) │  │     Activity       │  │ (User Home Page) │
└────────┬─────────┘  └─────────┬──────────┘  └────────┬─────────┘
         │                      │ Email Match          │ "Logout"
         └──────────────────────┼──────────────────────┘
                                ▼
                      ┌────────────────────┐
                      │NewPasswordActivity │
                      │  (Set New Password)│
                      └────────────────────┘
```

---

## 🛠️ Tech Stack & Architecture

| Component | Technology / Library |
| :--- | :--- |
| **Language** | Java 11 |
| **Platform** | Android (Min SDK: `24` / Target SDK: `37`) |
| **UI Framework** | Android XML (`AppCompatActivity`, `ConstraintLayout`, `MaterialComponents`) |
| **Build System** | Gradle with Kotlin DSL (`build.gradle.kts`) |
| **Data Persistence** | Android `SharedPreferences` (`"UserData"`) |
| **Architecture** | Component-Based Activity Architecture with `Intent` Navigation |

---

## 📂 Project Structure

```
MLExplorer/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/fawad/mlexplorer/
│   │       │   ├── MainActivity.java            # App launcher & welcome landing
│   │       │   ├── LoginActivity.java           # Authentication screen
│   │       │   ├── RegisterActivity.java        # User account registration
│   │       │   ├── ForgotPasswordActivity.java  # Email verification screen
│   │       │   ├── NewPasswordActivity.java     # Password update screen
│   │       │   └── DashboardActivity.java       # Authenticated home screen
│   │       └── res/
│   │           └── layout/                      # Android XML layout resources
│   │               ├── activity_main.xml
│   │               ├── activity_login.xml
│   │               ├── activity_register.xml
│   │               ├── activity_forgot_password.xml
│   │               ├── activity_new_password.xml
│   │               └── activity_dashboard.xml
│   └── build.gradle.kts                         # App level Gradle dependencies & SDK config
├── README.md                                    # Project documentation
└── AGENTS.md                                    # Agent context & architectural rules
```

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio** Ladybug (2024.2.1+) or newer
- **JDK 11** or higher
- **Android SDK Level 37** installed
- Emulator or physical device running **Android 7.0 (API 24)** or higher

### Installation & Setup

1. **Clone the Repository**
   ```bash
   git clone https://github.com/your-username/MLExplorer.git
   cd MLExplorer
   ```

2. **Open in Android Studio**
   - Open Android Studio and choose **Open an Existing Project**.
   - Select the `MLExplorer` root folder.

3. **Build & Sync Project**
   - Allow Gradle sync to download dependencies automatically.
   - Run a clean build via `Build > Rebuild Project`.

4. **Run the Application**
   - Select your connected emulator or physical device.
   - Click the green **Run ▶** button (Shift + F10).

---

## 🔒 Data & Persistence Note

Currently, user profiles are persisted using `SharedPreferences` locally on the device under the file name `"UserData"`. 
- **Saved fields:** `name`, `email`, `password`
- **Future Integration:** Designed to easily plug into remote authentication providers (e.g., Firebase Authentication or RESTful API backends) and Machine Learning models.

---

## 📝 License

Distributed under the MIT License. See `LICENSE` for more information.
