# MLExplorer - Agent & Application Context Document

This document provides a technical overview of how the **MLExplorer** Android application works, including its architecture, screen flows, data storage mechanisms, UI/UX design tokens, and operational guidelines.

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
- **UI Paradigm:** Material 3 XML Layouts with [`MaterialButton`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_main.xml), [`TextInputLayout`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_login.xml), and [`MaterialCardView`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_dashboard.xml)
- **Minimum / Target SDK:** Configured in [`build.gradle.kts`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/build.gradle.kts) (minSdk 24, compileSdk/targetSdk 37)
- **Documentation & Submissions:**
  - [`README.md`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/README.md) (Project documentation and technical overview, updated with project scope summary and UX guidelines note)
  - [`Assignment_1_Feasibility_Study.docx`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/Assignment_1_Feasibility_Study.docx) (Assignment 1 Feasibility Study Word Document - Max 2 pages)
  - [`Assignment_1_Feasibility_Study.md`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/Assignment_1_Feasibility_Study.md) (Markdown text of Assignment 1)
  - [`Assignment_3_Submission.md`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/Assignment_3_Submission.md) (Markdown text of Assignment 3 Submission Document)
  - [`Assignment_3_Submission.docx`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/Assignment_3_Submission.docx) (Generated Assignment 3 Submission Word Document with embedded high-resolution screenshots)
  - [`submission_document.md`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/submission_document.md) (Full comprehensive project submission document)
  - [`submission_document.docx`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/submission_document.docx) (Word document version of full project submission)

---

## 2. Architecture & Design System

- **Design System:** Material 3 DayNight design tokens with Deep Tech Indigo (`#4F46E5` light / `#818CF8` dark) and Teal accents (`#0D9488` light / `#2DD4BF` dark).
- **Edge-to-Edge Support:** Enabled across all activities (`WindowCompat.enableEdgeToEdge(getWindow())` + `ViewCompat.setOnApplyWindowInsetsListener`) for status and navigation bar insets.
- **Form Controls:** Outlined [`TextInputLayout`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_login.xml) fields with start vector icons and password visibility toggles.
- **Data Persistence:** 
  - **User Data:** Uses Android `SharedPreferences` under the file name `"UserData"`.
    - Keys stored: `"name"`, `"email"`, `"password"`.
  - **Machine Learning Topics Data:** Uses local **SQLite Database** (`mlexplorer.db`) managed via [`DatabaseHelper`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/DatabaseHelper.java).
    - Table: `topics` (`id`, `title`, `category`, `description`, `difficulty`, `is_saved`).
  - **ContentProvider (Offline Support):** Custom [`MLTopicContentProvider`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/MLTopicContentProvider.java) registered under `com.fawad.mlexplorer.provider` for structured internal and external data access (`content://com.fawad.mlexplorer.provider/topics`).
  - **External Cloud Synchronization:** Managed asynchronously via [`CloudSyncManager`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/CloudSyncManager.java) to sync local SQLite data with external REST cloud topics off the main UI thread.
- **State Flow & Navigation:** Direct `Intent`-based navigation between Activities.

---

## 3. Screen Structure & Flow

```
[MainActivity] (Landing & Feature Showcase)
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
- **Functionality:**
  - Configures edge-to-edge system bar insets.
  - Displays centered top platform badge (`badgeLayout`), centered hero brand logo badge, centered "Discover AI & Machine Learning" headline & subtitle, sleek Material 3 feature showcase card, and a prominent "Get Started" `MaterialButton` (`btnGetStarted`) to open `LoginActivity`.

### B. [`RegisterActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/RegisterActivity.java)
- **Layout:** [`activity_register.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_register.xml)
- **Functionality:**
  - Configures edge-to-edge system insets.
  - Outlined text input fields with start vector icons (`ic_person`, `ic_email`, `ic_lock`).
  - Collects Name, Email, Password, and Confirm Password.
  - Validates non-empty fields, email format (`Patterns.EMAIL_ADDRESS`), minimum password length (6 characters), and password confirmation matching.
  - On valid submission, saves `name`, `email`, and `password` to `SharedPreferences` (`"UserData"`).
  - Highlights bottom "Sign In" link formatted cleanly via `Html.fromHtml` with accent color.
  - Navigates to `LoginActivity` and finishes `RegisterActivity`.

### C. [`LoginActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/LoginActivity.java)
- **Layout:** [`activity_login.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_login.xml)
- **Functionality:**
  - Configures edge-to-edge system insets.
  - Outlined text input fields with start vector icons (`ic_email`, `ic_lock`) and password visibility toggle.
  - Highlights bottom "Register" link formatted cleanly via `Html.fromHtml` with accent color.
  - Validates credentials input against stored values in `SharedPreferences` (`"UserData"`).
  - On success, launches `DashboardActivity` with flags `FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK`.
  - Provides navigation links to `RegisterActivity` and `ForgotPasswordActivity`.

### D. [`ForgotPasswordActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/ForgotPasswordActivity.java)
- **Layout:** [`activity_forgot_password.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_forgot_password.xml)
- **Functionality:**
  - Configures edge-to-edge system insets.
  - Takes user's email input via outlined `TextInputLayout`, validates format.
  - Checks if the entered email matches the saved email in `SharedPreferences` (`"UserData"`).
  - On match, opens `NewPasswordActivity`, passing `email` as an Intent extra.

### E. [`NewPasswordActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/NewPasswordActivity.java)
- **Layout:** [`activity_new_password.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_new_password.xml)
- **Functionality:**
  - Configures edge-to-edge system insets.
  - Verifies recovery intent extra `email`.
  - Outlined password fields with start icons and password toggles.
  - Validates new password inputs (non-empty, length >= 6, password match).
  - Updates the stored password in `SharedPreferences` (`"UserData"`).
  - Returns to `LoginActivity` with `FLAG_ACTIVITY_CLEAR_TOP | FLAG_ACTIVITY_SINGLE_TOP`.

### F. [`DashboardActivity`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/DashboardActivity.java)
- **Layout:** [`activity_dashboard.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_dashboard.xml)
- **Functionality:**
  - Configures edge-to-edge system insets.
  - **Navigation Drawer (`DrawerLayout` + `NavigationView` + `nav_header.xml`):** Integrates MaterialToolbar with hamburger icon (`ActionBarDrawerToggle`) to access modules (Dashboard, ML Library, Saved Topics, Add Topic, About, Logout).
  - **Tab Navigation (`TabLayout`):** Scrollable category tabs ("All Topics", "Supervised", "Unsupervised", "Deep Learning", "Saved") to filter SQLite database records dynamically.
  - **Data Display (`RecyclerView` + `MLTopicAdapter`):** Renders ML topics directly from SQLite (`DatabaseHelper.java`).
  - **Options Menu (`menu_dashboard_options.xml`):** Application-level actions (Add Topic, Refresh Topics, Reset Sample Data, About ML Explorer, Logout).
  - **Context Menu (`menu_topic_context.xml`):** Long-press on list items triggers item options (Edit Topic, Delete Topic, Bookmark, Share).
  - **Popup Menu (`menu_topic_popup.xml`):** 3-dots overflow button click triggers quick card options (Quick View Details, Toggle Bookmark, Copy Description).
  - **Dialogs & Actions:** Interactive Material Alert Dialogs for Add/Edit topics, details popup, and delete confirmations.

### G. [`MLTopic.java`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/MLTopic.java)
- **Role:** Model class representing a Machine Learning topic.
- **Fields:** `id` (int), `title` (String), `category` (String), `description` (String), `difficulty` (String), `isSaved` (int).

### H. [`DatabaseHelper.java`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/DatabaseHelper.java)
- **Role:** `SQLiteOpenHelper` database manager.
- **Database:** `mlexplorer.db` (Version 1).
- **Features:** Auto-seeds initial ML topics (Linear Regression, Decision Trees, K-Means Clustering, CNNs, Transformers) and provides CRUD methods (`getAllTopics()`, `getTopicsByCategory()`, `getSavedTopics()`, `addTopic()`, `updateTopic()`, `deleteTopic()`, `toggleSaveTopic()`).

### I. [`MLTopicAdapter.java`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/MLTopicAdapter.java) & [`item_ml_topic.xml`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/item_ml_topic.xml)
- **Role:** Custom `RecyclerView.Adapter` and item layout for displaying Machine Learning topics.
- **Features:** Minimal & modern Material 3 card container (16dp rounded corners, 1.5dp elevation) with category chip, dynamic color-coded difficulty pill (Beginner, Intermediate, Advanced), title, description summary, top-right action button group (bookmark toggle and 3-dots overflow button), and details indicator. Handles click listeners for item view, bookmark button, popup menu, and context menu.

### J. [`MLTopicContentProvider.java`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/MLTopicContentProvider.java)
- **Role:** Custom `ContentProvider` for structured offline data access.
- **Authority:** `com.fawad.mlexplorer.provider`
- **Features:** Exposes `content://com.fawad.mlexplorer.provider/topics` endpoints for standard CRUD (`query`, `insert`, `update`, `delete`) over `mlexplorer.db` with observer notification support.

### K. [`CloudSyncManager.java`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/CloudSyncManager.java)
- **Role:** Asynchronous background cloud synchronization manager.
- **Features:** Executes off the main thread using Java `ExecutorService` and `Handler` to pull external cloud ML topics and update SQLite via `ContentResolver`, notifying UI callbacks.

### L. [`MLWebServiceClient.java`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/MLWebServiceClient.java) & REST Web Services
- **Role:** Asynchronous REST Web Service client using `HttpURLConnection`.
- **Features:** Interacts with external REST endpoints (`https://jsonplaceholder.typicode.com/posts`) for `GET` (fetching online ML research papers/articles) and `POST` (publishing user topics), updating local database upon response parsing.
- **Postman Testing Documentation:** Standardized test suite collection provided in [`ML_Explorer_Postman_Collection.json`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/ML_Explorer_Postman_Collection.json) and guide in [`Postman_API_Testing_Guide.md`](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/Postman_API_Testing_Guide.md).

---

## 5. Maintenance Checklist for Future Changes

Whenever any changes are made:
1. **New Screens/Activities:** Add entry under section 3 (Flow diagram) and section 4 (Component Deep Dive).
2. **Data Model / Storage Changes:** Update section 2 (Architecture & Design System) if database/SharedPreferences/API structure changes.
3. **UI/UX Changes:** Update layout references and design tokens described in section 2 and section 4.
4. **Dependencies / Build Changes:** Update section 1 or relevant tech stack notes.