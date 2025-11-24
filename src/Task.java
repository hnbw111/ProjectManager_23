package com.projectmanager.model;

import java.time.LocalDate;
import java.util.Objects;

public class Task {
    private String id;
    private String title;
    private String description;
    private TaskPriority priority;
    private TaskStatus status;
    private String assignee;
    private LocalDate dueDate;
    private LocalDate createdAt;

    public Task(String id, String title, String description, TaskPriority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = TaskStatus.TODO;
        this.createdAt = LocalDate.now();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public TaskPriority getPriority() { return priority; }
    public void setPriority(TaskPriority priority) { this.priority = priority; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public String getAssignee() { return assignee; }
    public void setAssignee(String assignee) { this.assignee = assignee; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

    public void moveToInProgress() {
        if (this.status == TaskStatus.TODO) {
            this.status = TaskStatus.IN_PROGRESS;
        }
    }

    public void complete() {
        this.status = TaskStatus.COMPLETED;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Task{id='%s', title='%s', status=%s, priority=%s, assignee='%s'}",
                id, title, status, priority, assignee);
    }
}
package com.projectmanager.model;

public enum ProjectStatus {
    PLANNING, IN_PROGRESS, COMPLETED, ON_HOLD, CANCELLED
}

package com.projectmanager.model;

public enum TaskStatus {
    TODO, IN_PROGRESS, COMPLETED, BLOCKED
}

package com.projectmanager.model;

public enum TaskPriority {
    LOW, MEDIUM, HIGH, URGENT
}
