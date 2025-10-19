package com.example.projectreportgenerator.config;

import com.example.projectreportgenerator.entity.Project;
import com.example.projectreportgenerator.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists
        if (projectRepository.count() > 0) {
            return; // Data already exists, skip initialization
        }

        // Create sample projects
        createSampleProjects();
    }

    private void createSampleProjects() {
        // Project 1: Payments Project
        Project paymentsProject = new Project();
        paymentsProject.setProjectName("Payments");
        paymentsProject.setReleaseDates(Arrays.asList(
            LocalDate.of(2025, 3, 9),
            LocalDate.of(2025, 3, 15)
        ));
        paymentsProject.setKeyFeatures("Invoice API\n" +
            "API endpoint migration\n" +
            "Read Notification Feature\n" +
            "Updated Currency List\n" +
            "Integreation Testing & support\n" +
            "Springboot Migration");
        paymentsProject.setSupportTasks("Regression validation\n" +
            "Integration testing with team");
        paymentsProject.setRiskIssues("NA");
        paymentsProject.setDevStories(43);
        paymentsProject.setBugs(27);
        paymentsProject.setCodeBug(20);
        paymentsProject.setEnvConfigBug(6);
        paymentsProject.setBugDesign(1);
        paymentsProject.setIntegrationBug(0);
        paymentsProject.setTotalAutomatedScenarios(3637);
        paymentsProject.setTotalManualScenarios(280);
        paymentsProject.setNewlyAddedScenarios(235);
        paymentsProject.setRegressionTests(3917);
        paymentsProject.setSmokeTests(90);
        projectRepository.save(paymentsProject);

        // Project 2: B2B Project
        Project b2bProject = new Project();
        b2bProject.setProjectName("iOS");
        b2bProject.setReleaseDates(Arrays.asList(
            LocalDate.of(2025, 3, 30)
        ));
        b2bProject.setKeyFeatures("iOS Mobile App\n" +
            "Content Management System");
        b2bProject.setSupportTasks("iOS Test Harness tool - Enhancement with latest changes");
        b2bProject.setRiskIssues("NA");
        b2bProject.setDevStories(20);
        b2bProject.setBugs(17);
        b2bProject.setCodeBug(15);
        b2bProject.setEnvConfigBug(1);
        b2bProject.setBugDesign(0);
        b2bProject.setIntegrationBug(1);
        b2bProject.setTotalAutomatedScenarios(2000);
        b2bProject.setTotalManualScenarios(0);
        b2bProject.setNewlyAddedScenarios(75);
        b2bProject.setRegressionTests(2075);
        b2bProject.setSmokeTests(410);
        projectRepository.save(b2bProject);

        // Project 3: GOAL Project
        Project goalProject = new Project();
        goalProject.setProjectName("GRIP");
        goalProject.setReleaseDates(Arrays.asList(
            LocalDate.of(2025, 3, 25)
        ));
        goalProject.setKeyFeatures("Grip Master Integration\n" +
            "One-step endpoint to send requests\n" +
            "Fix for Meeting Package\n" +
            "Implementation of rate plan sync endpoint");
        goalProject.setSupportTasks("Production Checkout\n" +
            "UAT Test Case Review and support");
        goalProject.setRiskIssues("NA");
        goalProject.setDevStories(9);
        goalProject.setBugs(7);
        goalProject.setCodeBug(5);
        goalProject.setEnvConfigBug(1);
        goalProject.setBugDesign(1);
        goalProject.setIntegrationBug(0);
        goalProject.setTotalAutomatedScenarios(2700);
        goalProject.setTotalManualScenarios(30);
        goalProject.setNewlyAddedScenarios(15);
        goalProject.setRegressionTests(2730);
        goalProject.setSmokeTests(20);
        projectRepository.save(goalProject);

        // Project 4: Additional Sample Project
        Project sampleProject = new Project();
        sampleProject.setProjectName("Add to Cart - Agent");
        sampleProject.setReleaseDates(Arrays.asList(
            LocalDate.of(2025, 4, 1),
            LocalDate.of(2025, 4, 15),
            LocalDate.of(2025, 5, 1)
        ));
        sampleProject.setKeyFeatures("User Authentication & Authorization\n" +
            "Product Catalog Management\n" +
            "Shopping Cart Implementation\n" +
            "Payment Gateway Integration\n" +
            "Order Management System\n" +
            "Inventory Tracking\n" +
            "Customer Support Portal");
        sampleProject.setSupportTasks("Database Migration & Optimization\n" +
            "API Documentation Updates\n" +
            "Performance Testing\n" +
            "Security Audit & Penetration Testing\n" +
            "Load Testing & Scalability Assessment");
        sampleProject.setRiskIssues("Third-party payment gateway dependency\n" +
            "High traffic during peak seasons\n" +
            "Data migration complexity");
        sampleProject.setDevStories(65);
        sampleProject.setBugs(42);
        sampleProject.setCodeBug(28);
        sampleProject.setEnvConfigBug(8);
        sampleProject.setBugDesign(4);
        sampleProject.setIntegrationBug(2);
        sampleProject.setTotalAutomatedScenarios(4500);
        sampleProject.setTotalManualScenarios(350);
        sampleProject.setNewlyAddedScenarios(180);
        sampleProject.setRegressionTests(4850);
        sampleProject.setSmokeTests(120);
        projectRepository.save(sampleProject);

        // Project 5: Mobile App Project
        Project mobileProject = new Project();
        mobileProject.setProjectName("Mobile Banking App");
        mobileProject.setReleaseDates(Arrays.asList(
            LocalDate.of(2025, 2, 28),
            LocalDate.of(2025, 3, 31)
        ));
        mobileProject.setKeyFeatures("Biometric Authentication\n" +
            "Account Balance & Transaction History\n" +
            "Money Transfer & Bill Payment\n" +
            "Investment Portfolio Management\n" +
            "Push Notifications\n" +
            "Offline Mode Support\n" +
            "Multi-language Support");
        mobileProject.setSupportTasks("App Store Submission Process\n" +
            "Cross-platform Testing\n" +
            "Accessibility Compliance Testing\n" +
            "Performance Optimization\n" +
            "Security Vulnerability Assessment");
        mobileProject.setRiskIssues("iOS App Store approval timeline\n" +
            "Android fragmentation issues\n" +
            "Regulatory compliance requirements");
        mobileProject.setDevStories(38);
        mobileProject.setBugs(25);
        mobileProject.setCodeBug(18);
        mobileProject.setEnvConfigBug(4);
        mobileProject.setBugDesign(2);
        mobileProject.setIntegrationBug(1);
        mobileProject.setTotalAutomatedScenarios(3200);
        mobileProject.setTotalManualScenarios(200);
        mobileProject.setNewlyAddedScenarios(95);
        mobileProject.setRegressionTests(3400);
        mobileProject.setSmokeTests(80);
        projectRepository.save(mobileProject);
    }
}
