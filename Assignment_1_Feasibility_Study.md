# Mobile App Development - Feasibility Study
**Assignment 1 | Instructor: Muhammad Azhar | Date: October 26**

---

### Project Metadata
- **Base Project Idea:** ML Explorer (`com.fawad.mlexplorer`)
- **Target Platform:** Native Android (Java 11 / Material 3 XML)
- **SDK Range:** Min SDK: 24 (Android 7.0) / Target SDK: 37 (Android 15/17)
- **Output Document:** `Assignment_1_Feasibility_Study.docx` (Maximum 2 Pages)

---

## 1. Executive Summary & Base Project Overview

**ML Explorer** is a native Android mobile application engineered using Java 11, Material 3 design tokens, XML component layouts, and Android `SharedPreferences` local data persistence. The app serves as a foundational platform for mobile learning and machine learning model interactions. It implements a complete production-grade authentication lifecycle (registration, login validation, two-stage password recovery) and an interactive dashboard featuring dynamic user avatars, learning progress tracking, and structured module exploration grids.

---

## 2. List of Features & Functional Requirements

| Feature Module | Functional Specification & Technical Description |
| :--- | :--- |
| **Landing & Onboarding** | Displays hero branding logo, platform value propositions, edge-to-edge system bar insets, and explicit Intent navigation to authentication flows. |
| **User Registration** | Collects Name, Email, Password, and Confirmation. Implements regex validation (`Patterns.EMAIL_ADDRESS`), min 6-char password enforcement, and stores credentials in `SharedPreferences` (`"UserData"`). |
| **User Authentication** | Verifies email and password input against locally stored user credentials. On success, launches Dashboard with activity stack clearing (`FLAG_ACTIVITY_NEW_TASK \| FLAG_ACTIVITY_CLEAR_TASK`). |
| **Password Recovery** | Two-stage verification flow: `ForgotPasswordActivity` matches input email with saved records, then passes Intent extras to `NewPasswordActivity` for secure credential update. |
| **User Dashboard** | Personalized home screen rendering user welcome header, dynamic avatar initial badge, search bar, active learning progress tracker, and a 2x2 interactive module grid. |
| **Session Management** | Provides secure logout clearing active activity backstacks and returning to `LoginActivity` with clean state reset. |

---

## 3. Resource Allocation & Technology Stack

| Resource Category | Technology / Library / Tool | Role & Implementation Purpose |
| :--- | :--- | :--- |
| **Development Environment** | Android Studio Ladybug (2024.2.1+) | Primary IDE for code editing, layout rendering, debugging, and Gradle build orchestration. |
| **Programming Language** | Java 11 (JDK 11) | Core runtime language for Activity logic, validation algorithms, and Android system event handlers. |
| **SDK & API Level** | Android SDK (minSdk 24, targetSdk 37) | Ensures backwards compatibility (Android 7.0+) while targeting latest Android 15/17 system behavior. |
| **UI Framework & Design** | Material Components & XML Layouts | Uses `ConstraintLayout`, `MaterialCardView`, `TextInputLayout`, `MaterialButton`, and DayNight themes. |
| **Data Persistence** | Android `SharedPreferences` (`"UserData"`) | Lightweight key-value storage for user profile data (Name, Email, Password) local caching. |
| **System & Window APIs** | `WindowCompat` & `ViewCompat` Insets API | Configures edge-to-edge layout, status bar, and navigation bar padding across device cutouts. |

---

## 4. Risk Factors & Resource Limitations

| Risk Domain | Identified Limitation / Risk Factor | Mitigation & Technical Resolution |
| :--- | :--- | :--- |
| **On-Device ML Hardware** | Heavy ML model execution can cause high RAM/CPU load and OOM on low-end devices (`minSdk 24`). | Offload inference to background worker threads, apply 8-bit model quantization, and fallback to cloud APIs. |
| **Local Data Security** | Unencrypted `SharedPreferences` files stored on disk can be accessed on rooted devices. | Migrate sensitive credentials to `EncryptedSharedPreferences` (Android Jetpack Security) or Keystore. |
| **Main Thread UI Blocking** | Executing synchronous disk operations or heavy processing on main UI thread triggers ANR errors. | Implement asynchronous threading models using `ExecutorServices` or Android `HandlerThread` dispatchers. |
| **System API Compatibility** | Behavioral changes between `minSdk 24` and `targetSdk 37` cause edge-to-edge layout clipping. | Wrap system bar padding logic inside `ViewCompat.setOnApplyWindowInsetsListener` wrappers. |
| **Library & SDK Drift** | Rapid updates in Google Play Services and AndroidX libraries introduce breaking API changes. | Pin strict version numbers in `libs.versions.toml` version catalog and run automated unit builds. |

---

## 5. Alternative Open-Source Technology Stack

| Component | Current Stack | Alternative Open-Source Stack | Key Architectural Advantages |
| :--- | :--- | :--- | :--- |
| **Mobile Framework** | Native Java / Android | **Flutter (Dart)** / **Kotlin Multiplatform** | Single codebase cross-platform deployment to iOS & Web with high UI performance. |
| **UI Toolkit** | Android XML Layouts | **Jetpack Compose (`androidx.compose`)** | Declarative state-driven UI paradigm reducing boilerplate code and layout hierarchy depth. |
| **Data Persistence** | `SharedPreferences` | **Room Database (SQLite)** / **DataStore** | Structured relational queries, compile-time SQL validation, type-safe reactive flow streams. |
| **ML Inference** | LiteRT / TensorFlow Lite | **ONNX Runtime Mobile** / **PyTorch Mobile** | Broader cross-platform model format support and specialized hardware acceleration graph execution. |
| **Backend Auth** | Local Key-Value Storage | **Supabase Auth** / **Firebase Open SDK** | Cloud user management, OAuth 2.0 social authentication, real-time database syncing, and JWT tokens. |

---

## 6. Base Project Android Studio IDE Screenshot

![Android Studio IDE Full-Screen Screenshot](ide_screenshot.png)
