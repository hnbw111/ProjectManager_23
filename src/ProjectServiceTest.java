package com.projectmanager;

import com.projectmanager.model.Project;
import com.projectmanager.model.TaskPriority;
import com.projectmanager.model.TaskStatus;
import com.projectmanager.service.ProjectService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProjectServiceTest {
    private ProjectService projectService;

    @BeforeEach
    void setUp() {
        projectService = new ProjectService();
    }

    @Test
    void testCreateProject() {
        Project project = projectService.createProject("Test Project", "Test Description");

        assertNotNull(project);
        assertNotNull(project.getId());
        assertEquals("Test Project", project.getName());
        assertEquals("Test Description", project.getDescription());
    }

    @Test
    void testAddTaskToProject() {
        Project project = projectService.createProject("Test Project", "Test Description");
        boolean result = projectService.addTaskToProject(project.getId(), "Test Task", "Task Description", TaskPriority.HIGH);

        assertTrue(result);
        assertEquals(1, project.getTasks().size());
        assertEquals("Test Task", project.getTasks().get(0).getTitle());
    }

    @Test
    void testAssignTask() {
        Project project = projectService.createProject("Test Project", "Test Description");
        projectService.addTaskToProject(project.getId(), "Test Task", "Task Description", TaskPriority.MEDIUM);
        String taskId = project.getTasks().get(0).getId();

        boolean result = projectService.assignTask(project.getId(), taskId, "John Doe");

        assertTrue(result);
        assertEquals("John Doe", project.getTasks().get(0).getAssignee());
    }

    @Test
    void testUpdateTaskStatus() {
        Project project = projectService.createProject("Test Project", "Test Description");
        projectService.addTaskToProject(project.getId(), "Test Task", "Task Description", TaskPriority.LOW);
        String taskId = project.getTasks().get(0).getId();

        boolean result = projectService.updateTaskStatus(project.getId(), taskId, TaskStatus.IN_PROGRESS);

        assertTrue(result);
        assertEquals(TaskStatus.IN_PROGRESS, project.getTasks().get(0).getStatus());
    }
}