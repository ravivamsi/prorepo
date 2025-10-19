package com.example.projectreportgenerator;

import com.example.projectreportgenerator.entity.Project;
import com.example.projectreportgenerator.repository.ProjectRepository;
import com.example.projectreportgenerator.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
class ProjectReportGeneratorApplicationTests {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private ProjectRepository projectRepository;

    @Test
    void contextLoads() {
        assertNotNull(projectService);
        assertNotNull(projectRepository);
    }

    @Test
    void testProjectCreation() {
        // Create a test project
        Project project = new Project();
        project.setProjectName("Test Project");
        project.setReleaseDates(Arrays.asList(LocalDate.now(), LocalDate.now().plusDays(30)));
        project.setKeyFeatures("Feature 1\nFeature 2\nFeature 3");
        project.setSupportTasks("Task 1\nTask 2");
        project.setRiskIssues("NA");
        project.setDevStories(10);
        project.setBugs(5);
        project.setCodeBug(3);
        project.setEnvConfigBug(1);
        project.setBugDesign(1);
        project.setIntegrationBug(0);
        project.setTotalAutomatedScenarios(100);
        project.setTotalManualScenarios(20);
        project.setNewlyAddedScenarios(15);
        project.setRegressionTests(120);
        project.setSmokeTests(10);

        // Save the project
        Project savedProject = projectService.saveProject(project);
        assertNotNull(savedProject.getId());
        assertEquals("Test Project", savedProject.getProjectName());
        assertEquals(10, savedProject.getDevStories());
        assertEquals(5, savedProject.getBugs());

        // Test bug percentage calculations
        assertEquals(60.0, savedProject.getCodeBugPercentage(), 0.1);
        assertEquals(20.0, savedProject.getEnvConfigBugPercentage(), 0.1);
        assertEquals(20.0, savedProject.getBugDesignPercentage(), 0.1);
        assertEquals(0.0, savedProject.getIntegrationBugPercentage(), 0.1);
    }

    @Test
    void testProjectRetrieval() {
        // Create and save a project
        Project project = new Project();
        project.setProjectName("Retrieval Test Project");
        project.setDevStories(5);
        project.setBugs(2);
        project.setCodeBug(1);
        project.setEnvConfigBug(1);
        project.setBugDesign(0);
        project.setIntegrationBug(0);
        project.setTotalAutomatedScenarios(50);
        project.setTotalManualScenarios(10);
        project.setNewlyAddedScenarios(5);
        project.setRegressionTests(60);
        project.setSmokeTests(5);

        Project savedProject = projectService.saveProject(project);

        // Retrieve the project
        List<Project> projects = projectService.getAllProjects();
        assertFalse(projects.isEmpty());
        assertTrue(projects.stream().anyMatch(p -> p.getProjectName().equals("Retrieval Test Project")));
    }
}
