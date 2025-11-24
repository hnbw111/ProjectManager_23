package com.projectmanager.service;

import com.projectmanager.dao.ProjectRepository;
import com.projectmanager.model.Project;
import com.projectmanager.model.Task;
import com.projectmanager.model.ProjectStatus;
import com.projectmanager.model.TaskStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService() {
        this.projectRepository = ProjectRepository.getInstance();
    }

    public Project createProject(String name, String description) {
        String projectId = "PROJ_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Project project = new Project(projectId, name, description);
        projectRepository.saveProject(project);
        return project;
    }

    public Optional<Project> getProject(String projectId) {
        return projectRepository.findProjectById(projectId);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAllProjects();
    }

    public boolean addTaskToProject(String projectId, String taskTitle, String taskDescription,
                                    com.projectmanager.model.TaskPriority priority) {
        Optional<Project> projectOpt = projectRepository.findProjectById(projectId);
        if (projectOpt.isPresent()) {
            Project project = projectOpt.get();
            String taskId = "TASK_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            Task task = new Task(taskId, taskTitle, taskDescription, priority);
            project.addTask(task);
            return true;
        }
        return false;
    }

    public boolean assignTask(String projectId, String taskId, String assignee) {
        Optional<Project> projectOpt = projectRepository.findProjectById(projectId);
        if (projectOpt.isPresent()) {
            Project project = projectOpt.get();
            return project.getTasks().stream()
                    .filter(task -> task.getId().equals(taskId))
                    .findFirst()
                    .map(task -> {
                        task.setAssignee(assignee);
                        return true;
                    })
                    .orElse(false);
        }
        return false;
    }

    public boolean updateTaskStatus(String projectId, String taskId, TaskStatus newStatus) {
        Optional<Project> projectOpt = projectRepository.findProjectById(projectId);
        if (projectOpt.isPresent()) {
            Project project = projectOpt.get();
            return project.getTasks().stream()
                    .filter(task -> task.getId().equals(taskId))
                    .findFirst()
                    .map(task -> {
                        task.setStatus(newStatus);
                        return true;
                    })
                    .orElse(false);
        }
        return false;
    }

    public boolean updateProjectStatus(String projectId, ProjectStatus newStatus) {
        Optional<Project> projectOpt = projectRepository.findProjectById(projectId);
        if (projectOpt.isPresent()) {
            Project project = projectOpt.get();
            project.setStatus(newStatus);
            return true;
        }
        return false;
    }

    public List<Project> getProjectsByStatus(ProjectStatus status) {
        return projectRepository.findProjectsByStatus(status);
    }

    public int getTotalProjectCount() {
        return projectRepository.getProjectCount();
    }
}