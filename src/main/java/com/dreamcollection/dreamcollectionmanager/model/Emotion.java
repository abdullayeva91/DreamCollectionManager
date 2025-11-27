package com.dreamcollection.dreamcollectionmanager.model;

public class Emotion {
    private String mood;
    private String description;

    public Emotion(){}

    public Emotion(String mood, String description) {
        this.mood = mood;
        this.description = description;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
