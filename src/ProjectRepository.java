package com.projectmanager.dao;

import com.projectmanager.model.Project;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ProjectRepository {
    private final Map<String, Project> projects = new ConcurrentHashMap<>();
    private static ProjectRepository instance;

    private ProjectRepository() {}

    public static synchronized ProjectRepository getInstance() {
        if (instance == null) {
            instance = new ProjectRepository();
        }
        return instance;
    }

    public void saveProject(Project project) {
        projects.put(project.getId(), project);
    }

    public Optional<Project> findProjectById(String id) {
        return Optional.ofNullable(projects.get(id));
    }

    public List<Project> findAllProjects() {
        return new ArrayList<>(projects.values());
    }

    public boolean deleteProject(String id) {
        return projects.remove(id) != null;
    }

    public List<Project> findProjectsByStatus(com.projectmanager.model.ProjectStatus status) {
        return projects.values().stream()
                .filter(project -> project.getStatus() == status)
                .toList();
    }

    public int getProjectCount() {
        return projects.size();
    }
}