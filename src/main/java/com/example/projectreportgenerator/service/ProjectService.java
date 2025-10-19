package com.example.projectreportgenerator.service;

import com.example.projectreportgenerator.entity.Project;
import com.example.projectreportgenerator.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {
    
    @Autowired
    private ProjectRepository projectRepository;
    
    public List<Project> getAllProjects() {
        return projectRepository.findAllByOrderByProjectNameAsc();
    }
    
    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }
    
    public Project saveProject(Project project) {
        return projectRepository.save(project);
    }
    
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }
    
    public List<Project> searchProjectsByName(String projectName) {
        return projectRepository.findByProjectNameContainingIgnoreCase(projectName);
    }
    
    public List<Project> getAllProjectsForReport() {
        return projectRepository.findAllByOrderByProjectNameAsc();
    }
}
