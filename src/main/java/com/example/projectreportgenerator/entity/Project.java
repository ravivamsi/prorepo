package com.example.projectreportgenerator.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "projects")
public class Project {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Project name is required")
    @Column(nullable = false)
    private String projectName;
    
    @ElementCollection
    @CollectionTable(name = "project_release_dates", joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "release_date")
    private List<LocalDate> releaseDates = new ArrayList<>();
    
    @Column(columnDefinition = "TEXT")
    private String keyFeatures;
    
    @Column(columnDefinition = "TEXT")
    private String supportTasks;
    
    @Column(columnDefinition = "TEXT")
    private String riskIssues;
    
    @NotNull(message = "Dev stories count is required")
    private Integer devStories;
    
    @NotNull(message = "Bugs count is required")
    private Integer bugs;
    
    @NotNull(message = "Bug design count is required")
    private Integer bugDesign;
    
    @NotNull(message = "Integration bug count is required")
    private Integer integrationBug;
    
    @NotNull(message = "Code bug count is required")
    private Integer codeBug;
    
    @NotNull(message = "Environment config bug count is required")
    private Integer envConfigBug;
    
    @NotNull(message = "Total automated scenarios count is required")
    private Integer totalAutomatedScenarios;
    
    @NotNull(message = "Total manual scenarios count is required")
    private Integer totalManualScenarios;
    
    @NotNull(message = "Newly added scenarios count is required")
    private Integer newlyAddedScenarios;
    
    @NotNull(message = "Regression tests count is required")
    private Integer regressionTests;
    
    @NotNull(message = "Smoke tests count is required")
    private Integer smokeTests;
    
    // Constructors
    public Project() {}
    
    public Project(String projectName, List<LocalDate> releaseDates, String keyFeatures, 
                  String supportTasks, String riskIssues, Integer devStories, Integer bugs,
                  Integer bugDesign, Integer integrationBug, Integer codeBug, Integer envConfigBug,
                  Integer totalAutomatedScenarios, Integer totalManualScenarios, 
                  Integer newlyAddedScenarios, Integer regressionTests, Integer smokeTests) {
        this.projectName = projectName;
        this.releaseDates = releaseDates;
        this.keyFeatures = keyFeatures;
        this.supportTasks = supportTasks;
        this.riskIssues = riskIssues;
        this.devStories = devStories;
        this.bugs = bugs;
        this.bugDesign = bugDesign;
        this.integrationBug = integrationBug;
        this.codeBug = codeBug;
        this.envConfigBug = envConfigBug;
        this.totalAutomatedScenarios = totalAutomatedScenarios;
        this.totalManualScenarios = totalManualScenarios;
        this.newlyAddedScenarios = newlyAddedScenarios;
        this.regressionTests = regressionTests;
        this.smokeTests = smokeTests;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getProjectName() {
        return projectName;
    }
    
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    
    public List<LocalDate> getReleaseDates() {
        return releaseDates;
    }
    
    public void setReleaseDates(List<LocalDate> releaseDates) {
        this.releaseDates = releaseDates;
    }
    
    public String getKeyFeatures() {
        return keyFeatures;
    }
    
    public void setKeyFeatures(String keyFeatures) {
        this.keyFeatures = keyFeatures;
    }
    
    public String getSupportTasks() {
        return supportTasks;
    }
    
    public void setSupportTasks(String supportTasks) {
        this.supportTasks = supportTasks;
    }
    
    public String getRiskIssues() {
        return riskIssues;
    }
    
    public void setRiskIssues(String riskIssues) {
        this.riskIssues = riskIssues;
    }
    
    public Integer getDevStories() {
        return devStories;
    }
    
    public void setDevStories(Integer devStories) {
        this.devStories = devStories;
    }
    
    public Integer getBugs() {
        return bugs;
    }
    
    public void setBugs(Integer bugs) {
        this.bugs = bugs;
    }
    
    public Integer getBugDesign() {
        return bugDesign;
    }
    
    public void setBugDesign(Integer bugDesign) {
        this.bugDesign = bugDesign;
    }
    
    public Integer getIntegrationBug() {
        return integrationBug;
    }
    
    public void setIntegrationBug(Integer integrationBug) {
        this.integrationBug = integrationBug;
    }
    
    public Integer getCodeBug() {
        return codeBug;
    }
    
    public void setCodeBug(Integer codeBug) {
        this.codeBug = codeBug;
    }
    
    public Integer getEnvConfigBug() {
        return envConfigBug;
    }
    
    public void setEnvConfigBug(Integer envConfigBug) {
        this.envConfigBug = envConfigBug;
    }
    
    public Integer getTotalAutomatedScenarios() {
        return totalAutomatedScenarios;
    }
    
    public void setTotalAutomatedScenarios(Integer totalAutomatedScenarios) {
        this.totalAutomatedScenarios = totalAutomatedScenarios;
    }
    
    public Integer getTotalManualScenarios() {
        return totalManualScenarios;
    }
    
    public void setTotalManualScenarios(Integer totalManualScenarios) {
        this.totalManualScenarios = totalManualScenarios;
    }
    
    public Integer getNewlyAddedScenarios() {
        return newlyAddedScenarios;
    }
    
    public void setNewlyAddedScenarios(Integer newlyAddedScenarios) {
        this.newlyAddedScenarios = newlyAddedScenarios;
    }
    
    public Integer getRegressionTests() {
        return regressionTests;
    }
    
    public void setRegressionTests(Integer regressionTests) {
        this.regressionTests = regressionTests;
    }
    
    public Integer getSmokeTests() {
        return smokeTests;
    }
    
    public void setSmokeTests(Integer smokeTests) {
        this.smokeTests = smokeTests;
    }
    
    // Helper methods for calculations
    public Integer getTotalBugCategories() {
        return bugDesign + integrationBug + codeBug + envConfigBug;
    }
    
    public Double getBugDesignPercentage() {
        if (getTotalBugCategories() == 0) return 0.0;
        return (double) bugDesign / getTotalBugCategories() * 100;
    }
    
    public Double getIntegrationBugPercentage() {
        if (getTotalBugCategories() == 0) return 0.0;
        return (double) integrationBug / getTotalBugCategories() * 100;
    }
    
    public Double getCodeBugPercentage() {
        if (getTotalBugCategories() == 0) return 0.0;
        return (double) codeBug / getTotalBugCategories() * 100;
    }
    
    public Double getEnvConfigBugPercentage() {
        if (getTotalBugCategories() == 0) return 0.0;
        return (double) envConfigBug / getTotalBugCategories() * 100;
    }
}
