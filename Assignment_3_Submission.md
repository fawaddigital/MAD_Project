# Assignment 3 Submission Document
## Application Name: ML Explorer
**Course:** Mobile Application Development (Java + XML)  
**Developer:** Fawad  
**GitHub Repository:** [https://github.com/fawaddigital/MAD_Project.git](https://github.com/fawaddigital/MAD_Project.git)  

---

## 1. Executive Summary & Overview

This project extends the **Assignment 2** ML Explorer Android application by implementing data display adapters, internal database integration via SQLite, category tab navigation, a navigation drawer, and three distinct types of Android menus (**Options Menu**, **Context Menu**, and **Popup Menu**).

All existing functionality from Assignment 2 (User Registration, Login, Forgot Password, New Password, and SharedPreferences persistent session management) remains fully functional and integrated with the new Assignment 3 architecture.

---

## 2. Technical Feature Breakdown

### A. Data Source Integration (SQLite Database)
- **Database Helper (`DatabaseHelper.java`)**: Manages the local `mlexplorer.db` database using `SQLiteOpenHelper`.
- **Pre-populated Seed Data**: Automatically inserts 5 machine learning topics upon database creation (Linear Regression, Decision Trees, K-Means Clustering, CNNs, Transformers).
- **CRUD Functionality**:
  - `getAllTopics()` / `getTopicsByCategory(category)` / `getSavedTopics()`
  - `addTopic(title, category, description, difficulty)`
  - `updateTopic(id, title, category, description, difficulty)`
  - `deleteTopic(id)`
  - `toggleSaveTopic(id, isSaved)`

### B. Custom Adapter & Data Display (`MLTopicAdapter.java` & `item_ml_topic.xml`)
- **RecyclerView Adapter**: Binds SQLite database records to interactive `MaterialCardView` items.
- **Card Elements**:
  - Category Chip (e.g. *Supervised*, *Deep Learning*)
  - Difficulty Badge (e.g. *Beginner*, *Advanced*)
  - Topic Title & Description summary
  - Interactive Bookmark toggle (`ImageButton`)
  - 3-dots Overflow Menu button (`ImageButton`)
- **Item Event Listeners**: Card click (Details view), Bookmark toggle, Popup menu trigger, and Context menu registration.

### C. Navigation System
1. **Navigation Drawer (`DrawerLayout` + `NavigationView`)**:
   - Accessed via top-left hamburger icon (`ActionBarDrawerToggle`).
   - Custom header layout (`nav_header.xml`) showing user avatar, full name, and email.
   - Menu items: *Dashboard Home*, *ML Topic Library*, *Saved Topics*, *Add New Topic*, *About*, *Logout*.
2. **Tab Navigation (`TabLayout`)**:
   - Scrollable tabs: *All Topics*, *Supervised*, *Unsupervised*, *Deep Learning*, *Saved*.
   - Dynamically filters the `RecyclerView` contents from SQLite based on selected category.

### D. Menus Implementation
1. **Options Menu (`menu_dashboard_options.xml`)**: App-bar level actions (Add Topic, Refresh Data, Reset Database, About ML Explorer, Logout).
2. **Context Menu (`menu_topic_context.xml`)**: Triggered by long-pressing any topic card (Edit Topic, Delete Topic, Toggle Bookmark, Share Topic).
3. **Popup Menu (`menu_topic_popup.xml`)**: Triggered by tapping the 3-dots icon on an item card (Quick View Details, Toggle Bookmark, Copy Description).

---

## 3. Core Source Code Snippets

### 1. SQLite Database Integration (`DatabaseHelper.java`)
```java
public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "mlexplorer.db";
    private static final int DATABASE_VERSION = 1;
    public static final String TABLE_TOPICS = "topics";

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_TOPICS + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "title TEXT, category TEXT, description TEXT, "
                + "difficulty TEXT, is_saved INTEGER DEFAULT 0)";
        db.execSQL(CREATE_TABLE);
        seedInitialTopics(db);
    }

    public List<MLTopic> getTopicsByCategory(String category) {
        if (category == null || category.equalsIgnoreCase("All Topics")) {
            return getAllTopics();
        }
        if (category.equalsIgnoreCase("Saved")) {
            return getSavedTopics();
        }
        List<MLTopic> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_TOPICS, null, "category=?",
                new String[]{category}, null, null, "id DESC");
        if (cursor.moveToFirst()) {
            do {
                list.add(new MLTopic(
                    cursor.getInt(0), cursor.getString(1),
                    cursor.getString(2), cursor.getString(3),
                    cursor.getString(4), cursor.getInt(5)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
```

### 2. Custom Adapter Implementation (`MLTopicAdapter.java`)
```java
public class MLTopicAdapter extends RecyclerView.Adapter<MLTopicAdapter.TopicViewHolder> {
    private List<MLTopic> topicList;
    private OnItemClickListener itemClickListener;

    @Override
    public void onBindViewHolder(@NonNull TopicViewHolder holder, int position) {
        MLTopic topic = topicList.get(position);
        holder.tvTitle.setText(topic.getTitle());
        holder.tvCategory.setText(topic.getCategory());
        holder.tvDescription.setText(topic.getDescription());
        holder.tvDifficulty.setText(topic.getDifficulty());

        holder.itemView.setOnClickListener(v -> {
            if (itemClickListener != null) itemClickListener.onItemClick(topic);
        });

        holder.itemView.setOnLongClickListener(v -> {
            v.setTag(topic);
            return false;
        });
    }
}
```

---

## 4. Application Output & Screenshots

> [!NOTE]
> Below are placeholders for application output screenshots to include in the submission report.

| Screen / Feature | Description | Screenshot Placeholder |
| :--- | :--- | :--- |
| **Main Dashboard & Database List** | Displays `RecyclerView` populated from SQLite database with category chips and action buttons. | `![Main Dashboard Screen](screenshots/main_dashboard.png)` |
| **Navigation Drawer** | Opened `DrawerLayout` showing user header (Avatar, Name, Email) and module shortcuts. | `![Navigation Drawer](screenshots/navigation_drawer.png)` |
| **Tab Navigation** | Category tabs (*Supervised*, *Deep Learning*, *Saved*) filtering topics dynamically. | `![Tab Navigation](screenshots/tab_navigation.png)` |
| **Options Menu** | App bar Options Menu displaying *Add Topic*, *Refresh*, *Reset Database*, *About*, *Logout*. | `![Options Menu](screenshots/options_menu.png)` |
| **Context Menu** | Long-press context menu on item card showing *Edit*, *Delete*, *Bookmark*, *Share*. | `![Context Menu](screenshots/context_menu.png)` |
| **Popup Menu** | 3-dots overflow popup menu on card showing *Quick Details*, *Toggle Bookmark*, *Copy Description*. | `![Popup Menu](screenshots/popup_menu.png)` |
| **GitHub Repository** | Screenshot showing updated commits on GitHub repo. | `![GitHub Repository](screenshots/github_repo.png)` |

---

## 5. GitHub Repository Information

- **Repository URL:** [https://github.com/fawaddigital/MAD_Project.git](https://github.com/fawaddigital/MAD_Project.git)
- **Branch:** `master`
- **Latest Commit:** `847ef0e` — *Implement Navigation Drawer, Tab Navigation, Options, Context, and Popup Menus in DashboardActivity*
