package com.sonarflow.test;

public class Task {

    private final String id;
    private final Runnable action;

    public Task(String id, Runnable action) {
        this.id = id;
        this.action = action;
    }

    public String getId() {
        return id;
    }

    public void execute() {
        action.run();
    }
}
