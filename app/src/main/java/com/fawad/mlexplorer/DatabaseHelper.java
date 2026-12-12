package com.fawad.mlexplorer;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "mlexplorer.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_TOPICS = "topics";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_DIFFICULTY = "difficulty";
    public static final String COLUMN_IS_SAVED = "is_saved";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TOPICS_TABLE = "CREATE TABLE " + TABLE_TOPICS + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_TITLE + " TEXT, "
                + COLUMN_CATEGORY + " TEXT, "
                + COLUMN_DESCRIPTION + " TEXT, "
                + COLUMN_DIFFICULTY + " TEXT, "
                + COLUMN_IS_SAVED + " INTEGER DEFAULT 0)";
        db.execSQL(CREATE_TOPICS_TABLE);

        seedInitialTopics(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TOPICS);
        onCreate(db);
    }

    private void seedInitialTopics(SQLiteDatabase db) {
        insertSeedTopic(db, "Linear Regression", "Supervised",
                "A linear approach to modeling relationships between scalar responses and explanatory variables.", "Beginner", 1);
        insertSeedTopic(db, "Decision Trees", "Supervised",
                "Non-parametric supervised learning method used for classification and regression.", "Beginner", 0);
        insertSeedTopic(db, "K-Means Clustering", "Unsupervised",
                "Vector quantization method aimed at partitioning observations into k clusters.", "Intermediate", 0);
        insertSeedTopic(db, "Convolutional Neural Networks", "Deep Learning",
                "Class of deep neural networks commonly applied to analyzing visual imagery.", "Advanced", 1);
        insertSeedTopic(db, "Transformer Architecture", "Deep Learning",
                "Deep learning model adopting self-attention mechanisms to weigh input data significance.", "Advanced", 0);
    }

    private void insertSeedTopic(SQLiteDatabase db, String title, String category, String description, String difficulty, int isSaved) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_DESCRIPTION, description);
        values.put(COLUMN_DIFFICULTY, difficulty);
        values.put(COLUMN_IS_SAVED, isSaved);
        db.insert(TABLE_TOPICS, null, values);
    }

    public List<MLTopic> getAllTopics() {
        List<MLTopic> topicList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_TOPICS + " ORDER BY " + COLUMN_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                String difficulty = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIFFICULTY));
                int isSaved = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_SAVED));

                topicList.add(new MLTopic(id, title, category, description, difficulty, isSaved));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return topicList;
    }

    public List<MLTopic> getTopicsByCategory(String category) {
        if (category == null || category.equalsIgnoreCase("All Topics")) {
            return getAllTopics();
        }
        if (category.equalsIgnoreCase("Saved")) {
            return getSavedTopics();
        }

        List<MLTopic> topicList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_TOPICS, null, COLUMN_CATEGORY + "=?",
                new String[]{category}, null, null, COLUMN_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String cat = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                String difficulty = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIFFICULTY));
                int isSaved = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_SAVED));

                topicList.add(new MLTopic(id, title, cat, description, difficulty, isSaved));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return topicList;
    }

    public List<MLTopic> getSavedTopics() {
        List<MLTopic> topicList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_TOPICS, null, COLUMN_IS_SAVED + "=?",
                new String[]{"1"}, null, null, COLUMN_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                String difficulty = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIFFICULTY));
                int isSaved = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_SAVED));

                topicList.add(new MLTopic(id, title, category, description, difficulty, isSaved));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return topicList;
    }

    public boolean addTopic(String title, String category, String description, String difficulty) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_DESCRIPTION, description);
        values.put(COLUMN_DIFFICULTY, difficulty);
        values.put(COLUMN_IS_SAVED, 0);

        long result = db.insert(TABLE_TOPICS, null, values);
        return result != -1;
    }

    public boolean updateTopic(int id, String title, String category, String description, String difficulty) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_DESCRIPTION, description);
        values.put(COLUMN_DIFFICULTY, difficulty);

        int rows = db.update(TABLE_TOPICS, values, COLUMN_ID + "=?", new String[]{Integer.toString(id)});
        return rows > 0;
    }

    public boolean deleteTopic(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_TOPICS, COLUMN_ID + "=?", new String[]{Integer.toString(id)});
        return rows > 0;
    }

    public boolean toggleSaveTopic(int id, int isSaved) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_IS_SAVED, isSaved);

        int rows = db.update(TABLE_TOPICS, values, COLUMN_ID + "=?", new String[]{Integer.toString(id)});
        return rows > 0;
    }
}
