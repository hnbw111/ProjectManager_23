package com.projectmanager;

import com.projectmanager.model.Project;
import com.projectmanager.model.Task;
import com.projectmanager.model.ProjectStatus;
import com.projectmanager.model.TaskStatus;
import com.projectmanager.model.TaskPriority;
import com.projectmanager.service.ProjectService;

import java.util.List;
import java.util.Scanner;

public class hkw{
    private static final ProjectService projectService = new ProjectService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Project Management System ===");
        initializeSampleData();

        while (true) {
            displayMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    createProject();
                    break;
                case "2":
                    listProjects();
                    break;
                case "3":
                    addTaskToProject();
                    break;
                case "4":
                    viewProjectDetails();
                    break;
                case "5":
                    updateTaskStatus();
                    break;
                case "6":
                    assignTask();
                    break;
                case "7":
                    displayStatistics();
                    break;
                case "0":
                    System.out.println("Thank you for using Project Management System!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Create New Project");
        System.out.println("2. List All Projects");
        System.out.println("3. Add Task to Project");
        System.out.println("4. View Project Details");
        System.out.println("5. Update Task Status");
        System.out.println("6. Assign Task to Team Member");
        System.out.println("7. Display Statistics");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void createProject() {
        System.out.print("Enter project name: ");
        String name = scanner.nextLine();
        System.out.print("Enter project description: ");
        String description = scanner.nextLine();

        Project project = projectService.createProject(name, description);
        System.out.println("Project created successfully: " + project);
    }

    private static void listProjects() {
        List<Project> projects = projectService.getAllProjects();
        if (projects.isEmpty()) {
            System.out.println("No projects found.");
        } else {
            System.out.println("\n=== All Projects ===");
            projects.forEach(project -> {
                System.out.printf("%s - Progress: %.1f%%\n",
                        project, project.getProgress());
            });
        }
    }

    private static void addTaskToProject() {
        System.out.print("Enter project ID: ");
        String projectId = scanner.nextLine();
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        System.out.println("Select priority: 1-LOW, 2-MEDIUM, 3-HIGH, 4-URGENT");
        String priorityChoice = scanner.nextLine();
        TaskPriority priority = switch (priorityChoice) {
            case "1" -> TaskPriority.LOW;
            case "2" -> TaskPriority.MEDIUM;
            case "3" -> TaskPriority.HIGH;
            case "4" -> TaskPriority.URGENT;
            default -> TaskPriority.MEDIUM;
        };

        boolean success = projectService.addTaskToProject(projectId, title, description, priority);
        if (success) {
            System.out.println("Task added successfully.");
        } else {
            System.out.println("Failed to add task. Project not found.");
        }
    }

    private static void viewProjectDetails() {
        System.out.print("Enter project ID: ");
        String projectId = scanner.nextLine();

        projectService.getProject(projectId).ifPresentOrElse(
                project -> {
                    System.out.println("\n=== Project Details ===");
                    System.out.println("ID: " + project.getId());
                    System.out.println("Name: " + project.getName());
                    System.out.println("Description: " + project.getDescription());
                    System.out.println("Status: " + project.getStatus());
                    System.out.println("Progress: " + String.format("%.1f%%", project.getProgress()));
                    System.out.println("Team Members: " + project.getTeamMembers());

                    System.out.println("\n=== Tasks ===");
                    if (project.getTasks().isEmpty()) {
                        System.out.println("No tasks found.");
                    } else {
                        project.getTasks().forEach(task -> {
                            System.out.printf("- %s (Assignee: %s, Status: %s)\n",
                                    task.getTitle(),
                                    task.getAssignee() != null ? task.getAssignee() : "Unassigned",
                                    task.getStatus());
                        });
                    }
                },
                () -> System.out.println("Project not found.")
        );
    }

    private static void updateTaskStatus() {
        System.out.print("Enter project ID: ");
        String projectId = scanner.nextLine();
        System.out.print("Enter task ID: ");
        String taskId = scanner.nextLine();

        System.out.println("Select new status: 1-TODO, 2-IN_PROGRESS, 3-COMPLETED, 4-BLOCKED");
        String statusChoice = scanner.nextLine();
        TaskStatus newStatus = switch (statusChoice) {
            case "1" -> TaskStatus.TODO;
            case "2" -> TaskStatus.IN_PROGRESS;
            case "3" -> TaskStatus.COMPLETED;
            case "4" -> TaskStatus.BLOCKED;
            default -> TaskStatus.TODO;
        };

        boolean success = projectService.updateTaskStatus(projectId, taskId, newStatus);
        if (success) {
            System.out.println("Task status updated successfully.");
        } else {
            System.out.println("Failed to update task status.");
        }
    }

    private static void assignTask() {
        System.out.print("Enter project ID: ");
        String projectId = scanner.nextLine();
        System.out.print("Enter task ID: ");
        String taskId = scanner.nextLine();
        System.out.print("Enter assignee name: ");
        String assignee = scanner.nextLine();

        boolean success = projectService.assignTask(projectId, taskId, assignee);
        if (success) {
            System.out.println("Task assigned successfully.");
        } else {
            System.out.println("Failed to assign task.");
        }
    }

    private static void displayStatistics() {
        int totalProjects = projectService.getTotalProjectCount();
        List<Project> inProgressProjects = projectService.getProjectsByStatus(ProjectStatus.IN_PROGRESS);
        List<Project> completedProjects = projectService.getProjectsByStatus(ProjectStatus.COMPLETED);

        System.out.println("\n=== Statistics ===");
        System.out.println("Total Projects: " + totalProjects);
        System.out.println("Projects in Progress: " + inProgressProjects.size());
        System.out.println("Completed Projects: " + completedProjects.size());

        if (totalProjects > 0) {
            double completionRate = (double) completedProjects.size() / totalProjects * 100;
            System.out.printf("Completion Rate: %.1f%%\n", completionRate);
        }
    }

    private static void initializeSampleData() {
        // Create sample projects and tasks for demonstration
        Project sampleProject = projectService.createProject("Website Redesign", "Redesign company website with modern UI");
        projectService.addTaskToProject(sampleProject.getId(), "Design Homepage", "Create new homepage layout", TaskPriority.HIGH);
        projectService.addTaskToProject(sampleProject.getId(), "Implement Backend", "Develop REST APIs", TaskPriority.MEDIUM);
        projectService.assignTask(sampleProject.getId(), sampleProject.getTasks().get(0).getId(), "Alice");
        projectService.assignTask(sampleProject.getId(), sampleProject.getTasks().get(1).getId(), "Bob");
        projectService.updateTaskStatus(sampleProject.getId(), sampleProject.getTasks().get(0).getId(), TaskStatus.IN_PROGRESS);

        Project anotherProject = projectService.createProject("Mobile App Development", "Develop cross-platform mobile application");
        projectService.addTaskToProject(anotherProject.getId(), "UI Design", "Design app screens", TaskPriority.HIGH);
        projectService.updateProjectStatus(anotherProject.getId(), ProjectStatus.IN_PROGRESS);

        System.out.println("Sample data initialized with 2 projects.");
    }
}
