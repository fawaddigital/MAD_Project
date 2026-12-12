package com.fawad.mlexplorer;

public class MLTopic {
    private final int id;
    private final String title;
    private final String category;
    private final String description;
    private final String difficulty;
    private int isSaved;

    public MLTopic(int id, String title, String category, String description, String difficulty, int isSaved) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.description = description;
        this.difficulty = difficulty;
        this.isSaved = isSaved;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public int getIsSaved() {
        return isSaved;
    }

    public boolean isSaved() {
        return isSaved == 1;
    }

    public void setIsSaved(int isSaved) {
        this.isSaved = isSaved;
    }
}
