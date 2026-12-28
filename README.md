# 🚀 ML Explorer - Android Application (Java + XML)

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android Platform" />
  <img src="https://img.shields.io/badge/Language-Java_11-007396?style=for-the-badge&logo=java&logoColor=white" alt="Java 11" />
  <img src="https://img.shields.io/badge/Min_SDK-24_(Android_7.0)-blue?style=for-the-badge" alt="Min SDK 24" />
  <img src="https://img.shields.io/badge/Target_SDK-37-orange?style=for-the-badge" alt="Target SDK 37" />
  <img src="https://img.shields.io/badge/UI-Material_Design_3_&_XML-7B1FA2?style=for-the-badge&logo=materialdesign&logoColor=white" alt="Material Design" />
</p>

---

## 📌 Overview

**ML Explorer** is an Android application built with **Java** and **Material 3 XML Layouts**. Extended for **Assignment 3**, it features full authentication (Login, Register, Password Recovery), an internal **SQLite Database** (`mlexplorer.db`), custom **RecyclerView Adapters**, a **Navigation Drawer**, category **Tab Navigation**, and 3 menu implementations (**Options Menu**, **Context Menu**, and **Popup Menu**).

It serves as an interactive platform for exploring and organizing core Machine Learning concepts, algorithms, and practical models.

Designed with modern Android development guidelines to deliver a smooth user experience across devices.

---

## ✨ Features (Assignments 2 & 3)

### 🔹 Authentication & Account Management
- 📱 **Landing Screen (`MainActivity`)**: Feature showcase and onboarding entry.
- 📝 **Account Registration (`RegisterActivity`)**: Input validation (email regex, min 6-char password, match check) saved to `SharedPreferences`.
- 🔐 **Login Engine (`LoginActivity`)**: Local credential verification and seamless session flow.
- 🔑 **Account Recovery (`ForgotPasswordActivity` & `NewPasswordActivity`)**: Password reset via registered email verification.

### 🔹 Assignment 3 Core Additions
- 💾 **Data Source Integration (SQLite)**: Integrated `SQLiteOpenHelper` (`DatabaseHelper.java`) managing local ML topics with auto-seeding and CRUD operations (add, edit, delete, query by category, bookmark).
- 🎴 **Custom RecyclerView Adapter (`MLTopicAdapter.java`)**: Custom card layout (`item_ml_topic.xml`) displaying category chips, difficulty badges, bookmark toggles, and action buttons.
- 📑 **Tab Navigation (`TabLayout`)**: Category filtering tabs ("All Topics", "Supervised", "Unsupervised", "Deep Learning", "Saved").
- 🚪 **Navigation Drawer (`DrawerLayout` + `NavigationView`)**: Side navigation menu with header displaying active user avatar, full name, and email.
- 📋 **Menus Implementation**:
  - **Options Menu**: App-bar actions (Add Topic, Refresh, Reset Database, About ML Explorer, Logout).
  - **Context Menu**: Long-press options on topic cards (Edit Topic, Delete Topic, Bookmark, Share).
  - **Popup Menu**: 3-dots card menu (Quick View Details, Toggle Bookmark, Copy Description).

---

## 🛠️ Tech Stack & Architecture

| Component | Technology / Library |
| :--- | :--- |
| **Language** | Java 11 |
| **Platform** | Android (Min SDK: `24` / Target SDK: `37`) |
| **UI Framework** | Android XML (`AppCompatActivity`, `DrawerLayout`, `NavigationView`, `TabLayout`, `RecyclerView`, `MaterialToolbar`) |
| **Data Persistence** | Android `SharedPreferences` ("UserData") & **SQLite Database** (`mlexplorer.db`) |
| **Navigation** | `DrawerLayout`, `TabLayout`, `Intent` Navigation |
| **Menus** | Options Menu, Context Menu, Popup Menu |

---

## 📂 Project Structure

```
MLExplorer/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/fawad/mlexplorer/
│   │       │   ├── MainActivity.java            # App launcher & landing
│   │       │   ├── LoginActivity.java           # Authentication screen
│   │       │   ├── RegisterActivity.java        # User account registration
│   │       │   ├── ForgotPasswordActivity.java  # Email verification screen
│   │       │   ├── NewPasswordActivity.java     # Password update screen
│   │       │   ├── DashboardActivity.java       # Home dashboard with drawer, tabs & menus
│   │       │   ├── MLTopic.java                 # Topic model entity
│   │       │   ├── MLTopicAdapter.java          # RecyclerView adapter
│   │       │   └── DatabaseHelper.java          # SQLite database helper
│   │       └── res/
│   │           ├── layout/                      # Layout XML resources
│   │           │   ├── activity_dashboard.xml   # Main screen with Drawer & Tabs
│   │           │   ├── item_ml_topic.xml        # Card item layout
│   │           │   ├── nav_header.xml           # Navigation drawer header
│   │           │   └── dialog_add_edit_topic.xml# Add/Edit topic dialog
│   │           └── menu/                        # Menu resources
│   │               ├── menu_drawer.xml          # Navigation drawer items
│   │               ├── menu_dashboard_options.xml# Options menu
│   │               ├── menu_topic_context.xml   # Context menu (long-press)
│   │               └── menu_topic_popup.xml     # Popup menu (3-dots overflow)
├── README.md                                    # Project documentation
├── AGENTS.md                                    # Developer & Agent architecture guidelines
└── Assignment_3_Submission.md                   # Submission document with code & screenshots
```

---

## 🔗 Repository Link

- **GitHub Repository**: [https://github.com/fawaddigital/MAD_Project.git](https://github.com/fawaddigital/MAD_Project.git)
- **Submission Document**: Included in repository as [Assignment_3_Submission.docx](Assignment_3_Submission.docx) and [Assignment_3_Submission.md](Assignment_3_Submission.md).
- **Postman API Collection**: Full REST testing guide available in [Postman_API_Testing_Guide.md](Postman_API_Testing_Guide.md).

---

## 📝 License
**Made by Team18**:
Distributed under the MIT License.
