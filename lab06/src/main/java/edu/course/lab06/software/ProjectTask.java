package edu.course.lab06.software;

import java.util.Objects;

public final class ProjectTask {
    private final long id;
    private final String title;
    private final String category;
    private final TaskStatus status;
    private final int effort;

    public ProjectTask(long id, String title, String category, TaskStatus status, int effort) {
        this.id = id;
        this.title = Objects.requireNonNull(title, "title");
        this.category = Objects.requireNonNull(category, "category");
        this.status = Objects.requireNonNull(status, "status");
        if (effort < 0) {
            throw new IllegalArgumentException("effort must be >= 0");
        }
        this.effort = effort;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public TaskStatus getStatus() { return status; }
    public int getEffort() { return effort; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProjectTask that)) return false;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }

    @Override
    public String toString() {
        return "ProjectTask{id=" + id + ", title='" + title + "', category='" + category
                + "', status=" + status + ", effort=" + effort + '}';
    }
}