# MLExplorer - Agent & Application Context Document

This document provides a technical overview of how the **MLExplorer** Android application works, including its architecture, screen flows, data storage mechanisms, and operational guidelines.

> [!IMPORTANT]
> **MANDATORY AGENT RULE:**
> **Any AI Agent working on this codebase MUST update this `AGENTS.md` file whenever ANY modification (small or large) is made to the codebase. No code, layout, manifest, configuration, or structural change is considered complete without updating `AGENTS.md`.**

---

## 🚨 Mandatory Agent Rules & Enforcement Policy

1. **Auto-Update Requirement:** Before marking any user task as completed, the AI Agent MUST inspect all modified/added/deleted files and update [`AGENTS.md`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/AGENTS.md) to reflect the exact new state.
2. **Scope of Updates:**
   - **Small Changes:** (e.g., changing string resources, adjusting field validations, tweaking layout constraints, adding toast messages) -> Update the corresponding component breakdown in Section 5.
   - **Large Changes:** (e.g., adding new Activities/Fragments, changing architecture/persistence mechanisms, updating dependencies) -> Update Sections 2, 3, 4, 5, and 6 as applicable.
3. **Execution Order:** Code edits -> Verify file state -> Update [`AGENTS.md`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/AGENTS.md) -> Respond to user.

## 1. Project Overview

- **Project Name:** ML Explorer
- **Package Name:** `com.fawad.mlexplorer`
- **Language:** Java (Android SDK)
- **UI Paradigm:** Android XML Layouts (`AppCompatActivity`)
- **Minimum / Target SDK:** Configured in [`build.gradle.kts`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/build.gradle.kts)
- **Documentation:** [`README.md`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/README.md) (Project documentation and technical overview)

---

## 2. Architecture & Data Persistence

- **Data Persistence:** Uses Android `SharedPreferences` under the file name `"UserData"`.
  - Keys stored:
    - `"name"` (String) - User's full name.
    - `"email"` (String) - Registered user email address.
    - `"password"` (String) - User password.
- **State Flow & Navigation:** Direct `Intent`-based navigation between Activities.

---

## 3. Screen Structure & Flow

```
[MainActivity] (Launcher)
       │
       ▼ (Get Started button)
[LoginActivity] ◄──────────────────┬─────────────────┐
       │                            │                 │
       ├────► [RegisterActivity] ───┘                 │
       │                                              │
       ├────► [ForgotPasswordActivity] ──► [NewPasswordActivity]
       │
       ▼ (Successful Login)
[DashboardActivity]
       │
       ▼ (Logout button)
[LoginActivity]
```

---

## 4. Component Deep Dive

### A. [`MainActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/MainActivity.java)
- **Manifest Role:** Main launcher activity (`android.intent.action.MAIN`, `android.intent.category.LAUNCHER`).
- **Layout:** [`activity_main.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_main.xml)
- **Functionality:** Welcomes the user with a landing page and a "Get Started" button (`btnGetStarted`) which opens `LoginActivity`.

### B. [`RegisterActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/RegisterActivity.java)
- **Layout:** [`activity_register.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_register.xml)
- **Functionality:**
  - Collects Name, Email, Password, and Confirm Password.
  - Validates non-empty fields, email format (`Patterns.EMAIL_ADDRESS`), minimum password length (6 characters), and password confirmation matching.
  - On valid submission, saves `name`, `email`, and `password` to `SharedPreferences` (`"UserData"`).
  - Navigates to `LoginActivity` and finishes `RegisterActivity`.

### C. [`LoginActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/LoginActivity.java)
- **Layout:** [`activity_login.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_login.xml)
- **Functionality:**
  - Configures edge-to-edge system insets.
  - Validates credentials input against stored values in `SharedPreferences` (`"UserData"`).
  - On success, launches `DashboardActivity` with flags `FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK`.
  - Provides navigation links to `RegisterActivity` and `ForgotPasswordActivity`.

### D. [`ForgotPasswordActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/ForgotPasswordActivity.java)
- **Layout:** [`activity_forgot_password.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_forgot_password.xml)
- **Functionality:**
  - Takes user's email input, validates format.
  - Checks if the entered email matches the saved email in `SharedPreferences` (`"UserData"`).
  - On match, opens `NewPasswordActivity`, passing `email` as an Intent extra.

### E. [`NewPasswordActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/NewPasswordActivity.java)
- **Layout:** [`activity_new_password.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_new_password.xml)
- **Functionality:**
  - Verifies recovery intent extra `email`.
  - Validates new password inputs (non-empty, length >= 6, password match).
  - Updates the stored password in `SharedPreferences` (`"UserData"`).
  - Returns to `LoginActivity` with `FLAG_ACTIVITY_CLEAR_TOP | FLAG_ACTIVITY_SINGLE_TOP`.

### F. [`DashboardActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/DashboardActivity.java)
- **Layout:** [`activity_dashboard.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_dashboard.xml)
- **Functionality:**
  - Authenticated user home screen.
  - Reads saved `"name"` from `SharedPreferences` (`"UserData"`) and displays a welcome header (`tvWelcome`).
  - Provides a Logout button (`btnLogout`) which clears activity stack and returns to `LoginActivity`.

---

## 5. Maintenance Checklist for Future Changes

Whenever any changes are made:
1. **New Screens/Activities:** Add entry under section 3 (Flow diagram) and section 4 (Component Deep Dive).
2. **Data Model / Storage Changes:** Update section 2 (Architecture & Data Persistence) if database/SharedPreferences/API structure changes.
3. **UI/UX Changes:** Update layout references and interactions described in section 4.
4. **Dependencies / Build Changes:** Update section 1 or relevant tech stack notes.
