package com.fawad.mlexplorer;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class MLTopicContentProvider extends ContentProvider {

    public static final String AUTHORITY = "com.fawad.mlexplorer.provider";
    public static final String PATH_TOPICS = "topics";
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/" + PATH_TOPICS);

    private static final int CODE_TOPICS = 100;
    private static final int CODE_TOPIC_WITH_ID = 101;

    private static final UriMatcher uriMatcher = new UriMatcher(UriMatcher.NO_MATCH);

    static {
        uriMatcher.addURI(AUTHORITY, PATH_TOPICS, CODE_TOPICS);
        uriMatcher.addURI(AUTHORITY, PATH_TOPICS + "/#", CODE_TOPIC_WITH_ID);
    }

    private DatabaseHelper databaseHelper;

    @Override
    public boolean onCreate() {
        databaseHelper = new DatabaseHelper(getContext());
        return true;
    }

    @Nullable
    @Override
    public Cursor query(@NonNull Uri uri, @Nullable String[] projection, @Nullable String selection,
                        @Nullable String[] selectionArgs, @Nullable String sortOrder) {
        SQLiteDatabase db = databaseHelper.getReadableDatabase();
        Cursor cursor;

        int match = uriMatcher.match(uri);
        switch (match) {
            case CODE_TOPICS:
                cursor = db.query(DatabaseHelper.TABLE_TOPICS, projection, selection, selectionArgs,
                        null, null, sortOrder != null ? sortOrder : DatabaseHelper.COLUMN_ID + " DESC");
                break;
            case CODE_TOPIC_WITH_ID:
                String id = uri.getLastPathSegment();
                String idSelection = DatabaseHelper.COLUMN_ID + "=?";
                String[] idArgs = new String[]{id};

                if (selection != null && !selection.trim().isEmpty()) {
                    idSelection = idSelection + " AND (" + selection + ")";
                    if (selectionArgs != null) {
                        String[] combinedArgs = new String[idArgs.length + selectionArgs.length];
                        System.arraycopy(idArgs, 0, combinedArgs, 0, idArgs.length);
                        System.arraycopy(selectionArgs, 0, combinedArgs, idArgs.length, selectionArgs.length);
                        idArgs = combinedArgs;
                    }
                }
                cursor = db.query(DatabaseHelper.TABLE_TOPICS, projection, idSelection, idArgs, null, null, sortOrder);
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }

        if (getContext() != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }

    @Nullable
    @Override
    public String getType(@NonNull Uri uri) {
        switch (uriMatcher.match(uri)) {
            case CODE_TOPICS:
                return "vnd.android.cursor.dir/vnd." + AUTHORITY + "." + PATH_TOPICS;
            case CODE_TOPIC_WITH_ID:
                return "vnd.android.cursor.item/vnd." + AUTHORITY + "." + PATH_TOPICS;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
    }

    @Nullable
    @Override
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues values) {
        int match = uriMatcher.match(uri);
        if (match != CODE_TOPICS) {
            throw new IllegalArgumentException("Invalid URI for insert: " + uri);
        }

        SQLiteDatabase db = databaseHelper.getWritableDatabase();
        long id = db.insert(DatabaseHelper.TABLE_TOPICS, null, values);

        if (id > 0) {
            Uri itemUri = ContentUris.withAppendedId(CONTENT_URI, id);
            if (getContext() != null) {
                getContext().getContentResolver().notifyChange(itemUri, null);
                getContext().getContentResolver().notifyChange(CONTENT_URI, null);
            }
            return itemUri;
        }

        return null;
    }

    @Override
    public int update(@NonNull Uri uri, @Nullable ContentValues values, @Nullable String selection,
                      @Nullable String[] selectionArgs) {
        SQLiteDatabase db = databaseHelper.getWritableDatabase();
        int rowsUpdated;

        int match = uriMatcher.match(uri);
        switch (match) {
            case CODE_TOPICS:
                rowsUpdated = db.update(DatabaseHelper.TABLE_TOPICS, values, selection, selectionArgs);
                break;
            case CODE_TOPIC_WITH_ID:
                String id = uri.getLastPathSegment();
                String idSelection = DatabaseHelper.COLUMN_ID + "=?";
                String[] idArgs = new String[]{id};

                if (selection != null && !selection.trim().isEmpty()) {
                    idSelection = idSelection + " AND (" + selection + ")";
                    if (selectionArgs != null) {
                        String[] combinedArgs = new String[idArgs.length + selectionArgs.length];
                        System.arraycopy(idArgs, 0, combinedArgs, 0, idArgs.length);
                        System.arraycopy(selectionArgs, 0, combinedArgs, idArgs.length, selectionArgs.length);
                        idArgs = combinedArgs;
                    }
                }
                rowsUpdated = db.update(DatabaseHelper.TABLE_TOPICS, values, idSelection, idArgs);
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }

        if (rowsUpdated > 0 && getContext() != null) {
            getContext().getContentResolver().notifyChange(uri, null);
            getContext().getContentResolver().notifyChange(CONTENT_URI, null);
        }

        return rowsUpdated;
    }

    @Override
    public int delete(@NonNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
        SQLiteDatabase db = databaseHelper.getWritableDatabase();
        int rowsDeleted;

        int match = uriMatcher.match(uri);
        switch (match) {
            case CODE_TOPICS:
                rowsDeleted = db.delete(DatabaseHelper.TABLE_TOPICS, selection, selectionArgs);
                break;
            case CODE_TOPIC_WITH_ID:
                String id = uri.getLastPathSegment();
                String idSelection = DatabaseHelper.COLUMN_ID + "=?";
                String[] idArgs = new String[]{id};

                if (selection != null && !selection.trim().isEmpty()) {
                    idSelection = idSelection + " AND (" + selection + ")";
                    if (selectionArgs != null) {
                        String[] combinedArgs = new String[idArgs.length + selectionArgs.length];
                        System.arraycopy(idArgs, 0, combinedArgs, 0, idArgs.length);
                        System.arraycopy(selectionArgs, 0, combinedArgs, idArgs.length, selectionArgs.length);
                        idArgs = combinedArgs;
                    }
                }
                rowsDeleted = db.delete(DatabaseHelper.TABLE_TOPICS, idSelection, idArgs);
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }

        if (rowsDeleted > 0 && getContext() != null) {
            getContext().getContentResolver().notifyChange(uri, null);
            getContext().getContentResolver().notifyChange(CONTENT_URI, null);
        }

        return rowsDeleted;
    }
}
