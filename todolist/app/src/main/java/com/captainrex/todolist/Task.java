
package com.captainrex.todolist;

public class Task {

    private int id;
    private String taskName;
    private boolean completed;

    public Task(int id, String taskName, boolean completed) {

        this.id = id;
        this.taskName = taskName;
        this.completed = completed;
    }

    public Task(String taskName, boolean completed) {

        this.taskName = taskName;
        this.completed = completed;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
