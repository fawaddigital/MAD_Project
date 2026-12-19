package com.fawad.mlexplorer;

import android.os.Handler;
import android.os.Looper;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MLWebServiceClient {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/posts";

    public interface ArticleCallback {
        void onSuccess(List<MLArticle> articles);
        void onError(String errorMessage);
    }

    public interface PublishCallback {
        void onSuccess(int responseCode, String responseMessage);
        void onError(String errorMessage);
    }

    public static class MLArticle {
        private final int id;
        private final String title;
        private final String summary;
        private final String category;

        public MLArticle(int id, String title, String summary, String category) {
            this.id = id;
            this.title = title;
            this.summary = summary;
            this.category = category;
        }

        public int getId() { return id; }
        public String getTitle() { return title; }
        public String getSummary() { return summary; }
        public String getCategory() { return category; }
    }

    private static final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    public static void fetchOnlineMLArticles(ArticleCallback callback) {
        executor.execute(() -> {
            HttpURLConnection connection = null;
            BufferedReader reader = null;
            try {
                URL url = new URL(BASE_URL + "?_limit=5");
                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(8000);
                connection.setReadTimeout(8000);
                connection.setRequestProperty("Accept", "application/json");

                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    reader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }

                    JSONArray jsonArray = new JSONArray(response.toString());
                    List<MLArticle> articles = new ArrayList<>();

                    String[] categories = {"Supervised", "Deep Learning", "Unsupervised", "Reinforcement Learning", "NLP"};

                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject obj = jsonArray.getJSONObject(i);
                        int id = obj.optInt("id", i + 1);
                        String rawTitle = obj.optString("title", "ML Article " + id);
                        String body = obj.optString("body", "No description available.");
                        String category = categories[i % categories.length];

                        // Capitalize title
                        String formattedTitle = rawTitle.substring(0, 1).toUpperCase() + rawTitle.substring(1);

                        articles.add(new MLArticle(id, "Online Paper: " + formattedTitle, body, category));
                    }

                    mainHandler.post(() -> {
                        if (callback != null) callback.onSuccess(articles);
                    });

                } else {
                    mainHandler.post(() -> {
                        if (callback != null) callback.onError("HTTP Error Code: " + responseCode);
                    });
                }
            } catch (Exception e) {
                mainHandler.post(() -> {
                    if (callback != null) callback.onError("Network Exception: " + e.getMessage());
                });
            } finally {
                if (reader != null) {
                    try { reader.close(); } catch (Exception ignored) {}
                }
                if (connection != null) {
                    connection.disconnect();
                }
            }
        });
    }

    public static void postMLArticle(String title, String category, String description, PublishCallback callback) {
        executor.execute(() -> {
            HttpURLConnection connection = null;
            try {
                URL url = new URL(BASE_URL);
                connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Content-Type", "application/json; utf-8");
                connection.setRequestProperty("Accept", "application/json");
                connection.setDoOutput(true);

                JSONObject payload = new JSONObject();
                payload.put("title", title);
                payload.put("category", category);
                payload.put("body", description);
                payload.put("userId", 1);

                try (OutputStream os = connection.getOutputStream()) {
                    byte[] input = payload.toString().getBytes(StandardCharsets.UTF_8);
                    os.write(input, 0, input.length);
                }

                int responseCode = connection.getResponseCode();
                mainHandler.post(() -> {
                    if (callback != null) {
                        if (responseCode == HttpURLConnection.HTTP_CREATED || responseCode == HttpURLConnection.HTTP_OK) {
                            callback.onSuccess(responseCode, "API Article published successfully! (HTTP " + responseCode + ")");
                        } else {
                            callback.onError("Failed with status code: " + responseCode);
                        }
                    }
                });

            } catch (Exception e) {
                mainHandler.post(() -> {
                    if (callback != null) callback.onError("POST Error: " + e.getMessage());
                });
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }
        });
    }
}
