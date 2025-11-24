package com.projectmanager.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

    public class Project {
        private String id;
        private String name;
        private String description;
        private LocalDate startDate;
        private LocalDate endDate;
        private ProjectStatus status;
        private List<Task> tasks;
        private List<String> teamMembers;

        public Project(String id, String name, String description) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.startDate = LocalDate.now();
            this.status = ProjectStatus.PLANNING;
            this.tasks = new ArrayList<>();
            this.teamMembers = new ArrayList<>();
        }

        // Getters and Setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

        public LocalDate getEndDate() { return endDate; }
        public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

        public ProjectStatus getStatus() { return status; }
        public void setStatus(ProjectStatus status) { this.status = status; }

        public List<Task> getTasks() { return tasks; }
        public void setTasks(List<Task> tasks) { this.tasks = tasks; }

        public List<String> getTeamMembers() { return teamMembers; }
        public void setTeamMembers(List<String> teamMembers) { this.teamMembers = teamMembers; }

        public void addTask(Task task) {
            tasks.add(task);
        }

        public void addTeamMember(String member) {
            teamMembers.add(member);
        }

        public double getProgress() {
            if (tasks.isEmpty()) return 0.0;
            long completedTasks = tasks.stream().filter(t -> t.getStatus() == TaskStatus.COMPLETED).count();
            return (double) completedTasks / tasks.size() * 100;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Project project = (Project) o;
            return Objects.equals(id, project.id);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }

        @Override
        public String toString() {
            return String.format("Project{id='%s', name='%s', status=%s, progress=%.1f%%}",
                    id, name, status, getProgress());
        }
    }

