package com.fawad.mlexplorer;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private MaterialToolbar toolbar;
    private TabLayout tabLayout;
    private RecyclerView recyclerViewTopics;
    private TextView tvEmptyView, tvWelcome, tvAvatarInitial, tvTopicCount;
    private Button btnLogout;
    private FloatingActionButton fabAddTopic;

    private DatabaseHelper databaseHelper;
    private MLTopicAdapter topicAdapter;
    private List<MLTopic> currentTopicList = new ArrayList<>();
    private String selectedCategory = "All Topics";
    private MLTopic selectedContextTopic = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            View appBar = findViewById(R.id.appBarLayout);
            if (appBar != null) {
                appBar.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            }
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Views
        drawerLayout = findViewById(R.id.main);
        navigationView = findViewById(R.id.navigationView);
        toolbar = findViewById(R.id.toolbar);
        tabLayout = findViewById(R.id.tabLayout);
        recyclerViewTopics = findViewById(R.id.recyclerViewTopics);
        tvEmptyView = findViewById(R.id.tvEmptyView);
        tvWelcome = findViewById(R.id.tvWelcome);
        tvAvatarInitial = findViewById(R.id.tvAvatarInitial);
        tvTopicCount = findViewById(R.id.tvTopicCount);
        btnLogout = findViewById(R.id.btnLogout);
        fabAddTopic = findViewById(R.id.fabAddTopic);

        // Setup Toolbar as ActionBar
        setSupportActionBar(toolbar);

        // Setup Navigation Drawer Toggle
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.app_name, R.string.app_name);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Setup Database Helper & User Data
        databaseHelper = new DatabaseHelper(this);
        setupUserDataAndNavHeader();

        // Setup RecyclerView & Adapter
        setupRecyclerView();

        // Setup Tabs
        setupTabs();

        // Setup Drawer Navigation Listener
        setupDrawerNavigation();

        // FAB Click Listener
        fabAddTopic.setOnClickListener(v -> showAddTopicDialog());

        // Logout Button Listener
        btnLogout.setOnClickListener(v -> logoutUser());

        // Register Context Menu for RecyclerView
        registerForContextMenu(recyclerViewTopics);

        // Load Initial Topics
        loadTopics();
    }

    private void setupUserDataAndNavHeader() {
        SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
        String name = preferences.getString("name", getString(R.string.default_student_name));
        String email = preferences.getString("email", "student@mlexplorer.com");

        tvWelcome.setText(getString(R.string.welcome_user, name));

        if (!name.trim().isEmpty()) {
            String initial = String.valueOf(name.trim().charAt(0)).toUpperCase();
            tvAvatarInitial.setText(initial);
        }

        // Setup Navigation Drawer Header
        View headerView = navigationView.getHeaderView(0);
        if (headerView != null) {
            TextView tvNavName = headerView.findViewById(R.id.tvNavUserName);
            TextView tvNavEmail = headerView.findViewById(R.id.tvNavUserEmail);
            TextView tvNavAvatar = headerView.findViewById(R.id.tvNavAvatarInitial);

            if (tvNavName != null) tvNavName.setText(name);
            if (tvNavEmail != null) tvNavEmail.setText(email);
            if (tvNavAvatar != null && !name.trim().isEmpty()) {
                tvNavAvatar.setText(String.valueOf(name.trim().charAt(0)).toUpperCase());
            }
        }
    }

    private void setupRecyclerView() {
        recyclerViewTopics.setLayoutManager(new LinearLayoutManager(this));
        topicAdapter = new MLTopicAdapter(currentTopicList);

        topicAdapter.setOnItemClickListener(this::showTopicDetailsDialog);

        topicAdapter.setOnBookmarkClickListener((topic, position) -> {
            int newSavedState = topic.isSaved() ? 0 : 1;
            boolean updated = databaseHelper.toggleSaveTopic(topic.getId(), newSavedState);
            if (updated) {
                topic.setIsSaved(newSavedState);
                topicAdapter.notifyItemChanged(position);
                String msg = topic.isSaved() ? "Saved to favorites" : "Removed from favorites";
                Toast.makeText(DashboardActivity.this, msg, Toast.LENGTH_SHORT).show();
                if ("Saved".equalsIgnoreCase(selectedCategory)) {
                    loadTopics();
                }
            }
        });

        topicAdapter.setOnOverflowClickListener(this::showPopupMenu);

        recyclerViewTopics.setAdapter(topicAdapter);
    }

    private void setupTabs() {
        tabLayout.addTab(tabLayout.newTab().setText("All Topics"));
        tabLayout.addTab(tabLayout.newTab().setText("Supervised"));
        tabLayout.addTab(tabLayout.newTab().setText("Unsupervised"));
        tabLayout.addTab(tabLayout.newTab().setText("Deep Learning"));
        tabLayout.addTab(tabLayout.newTab().setText("Saved"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getText() != null) {
                    selectedCategory = tab.getText().toString();
                    loadTopics();
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void setupDrawerNavigation() {
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            drawerLayout.closeDrawer(GravityCompat.START);

            if (id == R.id.nav_home) {
                selectTabByName("All Topics");
                return true;
            } else if (id == R.id.nav_library) {
                selectTabByName("All Topics");
                return true;
            } else if (id == R.id.nav_saved) {
                selectTabByName("Saved");
                return true;
            } else if (id == R.id.nav_add_topic) {
                showAddTopicDialog();
                return true;
            } else if (id == R.id.nav_sync_cloud) {
                triggerCloudSync();
                return true;
            } else if (id == R.id.nav_web_api) {
                triggerOnlineArticleFetch();
                return true;
            } else if (id == R.id.nav_about) {
                showAboutDialog();
                return true;
            } else if (id == R.id.nav_logout) {
                logoutUser();
                return true;
            }
            return false;
        });
    }

    private void selectTabByName(String tabName) {
        for (int i = 0; i < tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = tabLayout.getTabAt(i);
            if (tab != null && tabName.equalsIgnoreCase(String.valueOf(tab.getText()))) {
                tab.select();
                break;
            }
        }
    }

    private void loadTopics() {
        currentTopicList = databaseHelper.getTopicsByCategory(selectedCategory);
        topicAdapter.updateList(currentTopicList);

        tvTopicCount.setText(getString(R.string.topic_count_format, currentTopicList.size()));

        if (currentTopicList.isEmpty()) {
            tvEmptyView.setVisibility(View.VISIBLE);
            recyclerViewTopics.setVisibility(View.GONE);
        } else {
            tvEmptyView.setVisibility(View.GONE);
            recyclerViewTopics.setVisibility(View.VISIBLE);
        }
    }

    // --- OPTIONS MENU ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_dashboard_options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_add) {
            showAddTopicDialog();
            return true;
        } else if (id == R.id.action_refresh) {
            loadTopics();
            Toast.makeText(this, "Topics refreshed", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_sync_cloud) {
            triggerCloudSync();
            return true;
        } else if (id == R.id.action_web_api) {
            triggerOnlineArticleFetch();
            return true;
        } else if (id == R.id.action_reset) {
            databaseHelper.onUpgrade(databaseHelper.getWritableDatabase(), 1, 1);
            loadTopics();
            Toast.makeText(this, "Sample database reset", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        } else if (id == R.id.action_logout) {
            logoutUser();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void triggerCloudSync() {
        Toast.makeText(this, getString(R.string.syncing_cloud_data), Toast.LENGTH_SHORT).show();
        CloudSyncManager.performCloudSync(this, new CloudSyncManager.SyncCallback() {
            @Override
            public void onSyncSuccess(int itemsSynced, String message) {
                loadTopics();
                Toast.makeText(DashboardActivity.this, message, Toast.LENGTH_LONG).show();
            }

            @Override
            public void onSyncFailed(String errorMessage) {
                Toast.makeText(DashboardActivity.this, errorMessage, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void triggerOnlineArticleFetch() {
        Toast.makeText(this, getString(R.string.fetching_api_articles), Toast.LENGTH_SHORT).show();
        MLWebServiceClient.fetchOnlineMLArticles(new MLWebServiceClient.ArticleCallback() {
            @Override
            public void onSuccess(List<MLWebServiceClient.MLArticle> articles) {
                int imported = 0;
                for (MLWebServiceClient.MLArticle article : articles) {
                    boolean success = databaseHelper.addTopic(
                            article.getTitle(),
                            article.getCategory(),
                            article.getSummary(),
                            "Intermediate"
                    );
                    if (success) imported++;
                }

                loadTopics();
                new AlertDialog.Builder(DashboardActivity.this)
                        .setTitle("REST Web API Integration")
                        .setMessage("Successfully fetched " + articles.size() + " articles from online Web Service!\n\nImported " + imported + " new ML topics into database.")
                        .setPositiveButton("OK", null)
                        .show();
            }

            @Override
            public void onError(String errorMessage) {
                Toast.makeText(DashboardActivity.this, errorMessage, Toast.LENGTH_LONG).show();
            }
        });
    }

    // --- CONTEXT MENU ---
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        // Find tagged topic from child view
        View child = recyclerViewTopics.findChildViewUnder(v.getX(), v.getY());
        if (child != null && child.getTag() instanceof MLTopic) {
            selectedContextTopic = (MLTopic) child.getTag();
        } else {
            selectedContextTopic = getSelectedTopicFromFocus();
        }

        getMenuInflater().inflate(R.menu.menu_topic_context, menu);
        menu.setHeaderTitle(selectedContextTopic != null ? selectedContextTopic.getTitle() : "Topic Options");
    }

    private MLTopic getSelectedTopicFromFocus() {
        if (!currentTopicList.isEmpty()) {
            return currentTopicList.get(0);
        }
        return null;
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        if (selectedContextTopic == null && !currentTopicList.isEmpty()) {
            selectedContextTopic = currentTopicList.get(0);
        }

        if (selectedContextTopic == null) return super.onContextItemSelected(item);

        int id = item.getItemId();
        if (id == R.id.ctx_edit) {
            showEditTopicDialog(selectedContextTopic);
            return true;
        } else if (id == R.id.ctx_delete) {
            confirmDeleteTopic(selectedContextTopic);
            return true;
        } else if (id == R.id.ctx_toggle_save) {
            int newState = selectedContextTopic.isSaved() ? 0 : 1;
            databaseHelper.toggleSaveTopic(selectedContextTopic.getId(), newState);
            loadTopics();
            return true;
        } else if (id == R.id.ctx_share) {
            shareTopic(selectedContextTopic);
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // --- POPUP MENU ---
    private void showPopupMenu(View anchorView, MLTopic topic, int position) {
        PopupMenu popup = new PopupMenu(this, anchorView);
        popup.getMenuInflater().inflate(R.menu.menu_topic_popup, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.pop_details) {
                showTopicDetailsDialog(topic);
                return true;
            } else if (id == R.id.pop_toggle_save) {
                int newState = topic.isSaved() ? 0 : 1;
                databaseHelper.toggleSaveTopic(topic.getId(), newState);
                loadTopics();
                return true;
            } else if (id == R.id.pop_copy_desc) {
                showToast("Description: " + topic.getDescription());
                return true;
            }
            return false;
        });

        popup.show();
    }

    // --- DIALOGS (ADD, EDIT, DETAILS, ABOUT) ---
    private void showAddTopicDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add New ML Topic");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_edit_topic, null);
        EditText etTitle = view.findViewById(R.id.etTopicTitle);
        EditText etCategory = view.findViewById(R.id.etTopicCategory);
        EditText etDescription = view.findViewById(R.id.etTopicDescription);
        EditText etDifficulty = view.findViewById(R.id.etTopicDifficulty);

        builder.setView(view);
        builder.setPositiveButton("Add", (dialog, which) -> {
            String title = etTitle.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String difficulty = etDifficulty.getText().toString().trim();

            if (title.isEmpty() || category.isEmpty() || description.isEmpty()) {
                showToast("Please fill in all required fields");
                return;
            }

            if (difficulty.isEmpty()) difficulty = "Beginner";

            boolean success = databaseHelper.addTopic(title, category, description, difficulty);
            if (success) {
                showToast("Topic added successfully");
                loadTopics();
            } else {
                showToast("Failed to add topic");
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showEditTopicDialog(MLTopic topic) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit ML Topic");

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_edit_topic, null);
        EditText etTitle = view.findViewById(R.id.etTopicTitle);
        EditText etCategory = view.findViewById(R.id.etTopicCategory);
        EditText etDescription = view.findViewById(R.id.etTopicDescription);
        EditText etDifficulty = view.findViewById(R.id.etTopicDifficulty);

        etTitle.setText(topic.getTitle());
        etCategory.setText(topic.getCategory());
        etDescription.setText(topic.getDescription());
        etDifficulty.setText(topic.getDifficulty());

        builder.setView(view);
        builder.setPositiveButton("Save", (dialog, which) -> {
            String title = etTitle.getText().toString().trim();
            String category = etCategory.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String difficulty = etDifficulty.getText().toString().trim();

            if (title.isEmpty() || category.isEmpty() || description.isEmpty()) {
                showToast("Fields cannot be empty");
                return;
            }

            boolean success = databaseHelper.updateTopic(topic.getId(), title, category, description, difficulty);
            if (success) {
                showToast("Topic updated");
                loadTopics();
            } else {
                showToast("Failed to update topic");
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void confirmDeleteTopic(MLTopic topic) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Topic")
                .setMessage("Are you sure you want to delete '" + topic.getTitle() + "'?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    boolean deleted = databaseHelper.deleteTopic(topic.getId());
                    if (deleted) {
                        showToast("Topic deleted");
                        loadTopics();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showTopicDetailsDialog(MLTopic topic) {
        new AlertDialog.Builder(this)
                .setTitle(topic.getTitle())
                .setMessage("Category: " + topic.getCategory() + "\n"
                        + "Difficulty: " + topic.getDifficulty() + "\n\n"
                        + topic.getDescription())
                .setPositiveButton("Close", null)
                .show();
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("About ML Explorer")
                .setMessage("ML Explorer v1.0\nAssignment 3 - Data Integration, Navigation Drawer, Tab Layout & Menus.\n\nDeveloped for Mobile Application Development.")
                .setPositiveButton("OK", null)
                .show();
    }

    private void shareTopic(MLTopic topic) {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, topic.getTitle());
        shareIntent.putExtra(Intent.EXTRA_TEXT, topic.getTitle() + " (" + topic.getCategory() + "): " + topic.getDescription());
        startActivity(Intent.createChooser(shareIntent, "Share ML Topic"));
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void logoutUser() {
        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
