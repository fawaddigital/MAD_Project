package com.fawad.mlexplorer;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CloudSyncManager {

    public interface SyncCallback {
        void onSyncSuccess(int itemsSynced, String message);
        void onSyncFailed(String errorMessage);
    }

    private static final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    public static void performCloudSync(Context context, SyncCallback callback) {
        executor.execute(() -> {
            try {
                // Simulate network latency for cloud REST API fetch
                Thread.sleep(1200);

                List<ContentValues> remoteTopics = getRemoteCloudTopics();
                ContentResolver resolver = context.getContentResolver();
                int newItemsAdded = 0;

                for (ContentValues values : remoteTopics) {
                    String title = values.getAsString(DatabaseHelper.COLUMN_TITLE);

                    // Check if topic already exists locally via ContentProvider query
                    Cursor cursor = resolver.query(
                            MLTopicContentProvider.CONTENT_URI,
                            new String[]{DatabaseHelper.COLUMN_ID},
                            DatabaseHelper.COLUMN_TITLE + "=?",
                            new String[]{title},
                            null
                    );

                    boolean exists = cursor != null && cursor.getCount() > 0;
                    if (cursor != null) {
                        cursor.close();
                    }

                    if (!exists) {
                        Uri insertedUri = resolver.insert(MLTopicContentProvider.CONTENT_URI, values);
                        if (insertedUri != null) {
                            newItemsAdded++;
                        }
                    }
                }

                final int syncedCount = newItemsAdded;
                mainHandler.post(() -> {
                    if (callback != null) {
                        if (syncedCount > 0) {
                            callback.onSyncSuccess(syncedCount, syncedCount + " new cloud ML topics synchronized successfully!");
                        } else {
                            callback.onSyncSuccess(0, "All local topics are already up to date with the cloud.");
                        }
                    }
                });

            } catch (Exception e) {
                mainHandler.post(() -> {
                    if (callback != null) {
                        callback.onSyncFailed("Cloud Sync Error: " + e.getMessage());
                    }
                });
            }
        });
    }

    private static List<ContentValues> getRemoteCloudTopics() {
        List<ContentValues> list = new ArrayList<>();

        ContentValues cv1 = new ContentValues();
        cv1.put(DatabaseHelper.COLUMN_TITLE, "Generative Adversarial Networks");
        cv1.put(DatabaseHelper.COLUMN_CATEGORY, "Deep Learning");
        cv1.put(DatabaseHelper.COLUMN_DESCRIPTION, "Generative model framework pitting two neural networks against each other in a game-theoretic scenario.");
        cv1.put(DatabaseHelper.COLUMN_DIFFICULTY, "Advanced");
        cv1.put(DatabaseHelper.COLUMN_IS_SAVED, 0);
        list.add(cv1);

        ContentValues cv2 = new ContentValues();
        cv2.put(DatabaseHelper.COLUMN_TITLE, "Support Vector Machines (SVM)");
        cv2.put(DatabaseHelper.COLUMN_CATEGORY, "Supervised");
        cv2.put(DatabaseHelper.COLUMN_DESCRIPTION, "Supervised learning models with associated learning algorithms that analyze data for classification and regression.");
        cv2.put(DatabaseHelper.COLUMN_DIFFICULTY, "Intermediate");
        cv2.put(DatabaseHelper.COLUMN_IS_SAVED, 0);
        list.add(cv2);

        ContentValues cv3 = new ContentValues();
        cv3.put(DatabaseHelper.COLUMN_TITLE, "Reinforcement Learning (Q-Learning)");
        cv3.put(DatabaseHelper.COLUMN_CATEGORY, "Unsupervised");
        cv3.put(DatabaseHelper.COLUMN_DESCRIPTION, "Model-free reinforcement learning algorithm to learn the value of an action in a particular state.");
        cv3.put(DatabaseHelper.COLUMN_DIFFICULTY, "Advanced");
        cv3.put(DatabaseHelper.COLUMN_IS_SAVED, 0);
        list.add(cv3);

        return list;
    }
}
