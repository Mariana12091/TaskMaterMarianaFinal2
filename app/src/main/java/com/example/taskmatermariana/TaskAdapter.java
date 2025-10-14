package com.example.taskmatermariana;

public class TaskAdapter {
    private String name;
    private String type;
    private float difficulty;
    private boolean isHighPriority;
    private boolean isCompleted;

    public TaskAdapter(String name, String type, float difficulty, boolean isHighPriority, boolean isCompleted) {
        this.name = name;
        this.type = type;
        this.difficulty = difficulty;
        this.isHighPriority = isHighPriority;
        this.isCompleted = isCompleted;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public float getDifficulty() { return difficulty; }
    public boolean isHighPriority() { return isHighPriority; }
    public boolean isCompleted() { return isCompleted; }

    public void setCompleted(boolean completed) { isCompleted = completed; }
}