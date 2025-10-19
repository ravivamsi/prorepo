package com.example.projectreportgenerator.controller;

import com.example.projectreportgenerator.entity.Project;
import com.example.projectreportgenerator.service.EmailService;
import com.example.projectreportgenerator.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class ProjectController {
    
    @Autowired
    private ProjectService projectService;
    
    @Autowired
    private EmailService emailService;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("project", new Project());
        return "index";
    }
    
    @PostMapping("/projects")
    public String saveProject(@Valid @ModelAttribute("project") Project project, 
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "index";
        }
        
        projectService.saveProject(project);
        return "redirect:/projects";
    }
    
    @GetMapping("/projects")
    public String getAllProjects(Model model) {
        List<Project> projects = projectService.getAllProjects();
        model.addAttribute("projects", projects);
        return "projects";
    }
    
    @GetMapping("/projects/{id}")
    public String getProject(@PathVariable Long id, Model model) {
        Optional<Project> project = projectService.getProjectById(id);
        if (project.isPresent()) {
            model.addAttribute("project", project.get());
            return "project-detail";
        }
        return "redirect:/projects";
    }
    
    @GetMapping("/projects/{id}/edit")
    public String editProject(@PathVariable Long id, Model model) {
        Optional<Project> project = projectService.getProjectById(id);
        if (project.isPresent()) {
            model.addAttribute("project", project.get());
            return "edit-project";
        }
        return "redirect:/projects";
    }
    
    @PostMapping("/projects/{id}/edit")
    public String updateProject(@PathVariable Long id, @Valid @ModelAttribute("project") Project project,
                               BindingResult result) {
        if (result.hasErrors()) {
            return "edit-project";
        }
        
        project.setId(id);
        projectService.saveProject(project);
        return "redirect:/projects";
    }
    
    @PostMapping("/projects/{id}/delete")
    public String deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return "redirect:/projects";
    }
    
    @GetMapping("/report")
    public String generateReport(Model model) {
        List<Project> projects = projectService.getAllProjectsForReport();
        model.addAttribute("projects", projects);
        return "report";
    }
    
    @PostMapping("/report/email")
    public String emailReport(@RequestParam("email") String email, Model model) {
        try {
            List<Project> projects = projectService.getAllProjectsForReport();
            String htmlContent = generateHtmlReport(projects);
            
            emailService.sendHtmlEmail(email, "Project Report", htmlContent);
            model.addAttribute("successMessage", "Report sent successfully to " + email);
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Failed to send email: " + e.getMessage());
        }
        
        model.addAttribute("projects", projectService.getAllProjectsForReport());
        return "report";
    }
    
    private String generateHtmlReport(List<Project> projects) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html><head>");
        html.append("<title>Project Report</title>");
        html.append("<style>");
        html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
        html.append(".project-section { margin-bottom: 30px; border: 1px solid #ddd; padding: 20px; }");
        html.append(".project-header { display: flex; align-items: center; margin-bottom: 15px; }");
        html.append(".project-name { font-size: 24px; font-weight: bold; margin-right: 20px; }");
        html.append(".timeline { display: flex; gap: 10px; }");
        html.append(".release-date { background: #28a745; color: white; padding: 5px 10px; border-radius: 15px; font-size: 12px; }");
        html.append(".content-grid { display: grid; grid-template-columns: 1fr 1fr 1fr 1fr; gap: 20px; }");
        html.append(".info-block { background: #e3f2fd; padding: 15px; border-radius: 5px; }");
        html.append(".chart-container { background: white; padding: 15px; border-radius: 5px; border: 1px solid #ddd; }");
        html.append("h3 { margin-top: 0; color: #1976d2; }");
        html.append("ul { margin: 0; padding-left: 20px; }");
        html.append("</style>");
        html.append("</head><body>");
        
        for (Project project : projects) {
            html.append("<div class='project-section'>");
            
            // Project header with name and timeline
            html.append("<div class='project-header'>");
            html.append("<div class='project-name'>").append(project.getProjectName()).append("</div>");
            html.append("<div class='timeline'>");
            for (var date : project.getReleaseDates()) {
                html.append("<span class='release-date'>").append(date.toString()).append("</span>");
            }
            html.append("</div>");
            html.append("</div>");
            
            // Content grid
            html.append("<div class='content-grid'>");
            
            // Key Features
            html.append("<div class='info-block'>");
            html.append("<h3>Key Features Delivered:</h3>");
            html.append("<div>").append(project.getKeyFeatures() != null ? project.getKeyFeatures().replace("\n", "<br>") : "").append("</div>");
            html.append("</div>");
            
            // Support Tasks & Risk Issues
            html.append("<div class='info-block'>");
            html.append("<h3> Support Tasks:</h3>");
            html.append("<div>").append(project.getSupportTasks() != null ? project.getSupportTasks().replace("\n", "<br>") : "").append("</div>");
            html.append("<hr>");
            html.append("<h3>Risk / Issues:</h3>");
            html.append("<div>").append(project.getRiskIssues() != null ? project.getRiskIssues() : "NA").append("</div>");
            html.append("</div>");
            
            // Dev Stories & Bugs Chart
            html.append("<div class='chart-container'>");
            html.append("<h3>Dev Stories & Bugs</h3>");
            html.append("<div>Dev Stories: ").append(project.getDevStories()).append("</div>");
            html.append("<div>Bugs: ").append(project.getBugs()).append("</div>");
            html.append("</div>");
            
            // Bug Category Pie Chart
            html.append("<div class='chart-container'>");
            html.append("<h3>Bug Category</h3>");
            html.append("<div>Code: ").append(String.format("%.0f%%", project.getCodeBugPercentage())).append("</div>");
            html.append("<div>Env. Config: ").append(String.format("%.0f%%", project.getEnvConfigBugPercentage())).append("</div>");
            html.append("<div>Design: ").append(String.format("%.0f%%", project.getBugDesignPercentage())).append("</div>");
            html.append("<div>Integration: ").append(String.format("%.0f%%", project.getIntegrationBugPercentage())).append("</div>");
            html.append("</div>");
            
            // Test Scenarios
            html.append("<div class='info-block'>");
            html.append("<h3>Test Scenarios</h3>");
            html.append("<div><strong>Total Automated Test Scenarios:</strong> ").append(project.getTotalAutomatedScenarios()).append("</div>");
            html.append("<div><strong>Total Manual Test Scenarios:</strong> ").append(project.getTotalManualScenarios()).append("</div>");
            html.append("<div><strong>Newly added for current Release:</strong> +").append(project.getNewlyAddedScenarios()).append("</div>");
            html.append("</div>");
            
            // Regression & Smoke Tests
            html.append("<div class='chart-container'>");
            html.append("<h3>Regression & Smoke</h3>");
            html.append("<div>Regression: ").append(project.getRegressionTests()).append("</div>");
            html.append("<div>Smoke: ").append(project.getSmokeTests()).append("</div>");
            html.append("</div>");
            
            html.append("</div>");
            html.append("</div>");
        }
        
        html.append("</body></html>");
        return html.toString();
    }
}
