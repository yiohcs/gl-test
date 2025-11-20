package com.example.gltest.service;

import com.example.gltest.model.Project;
import com.example.gltest.model.dto.ProjectCreateDto;
import com.example.gltest.model.dto.ProjectUpdateDto;
import com.example.gltest.repository.GitLabRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProjectService {

    private final GitLabRepository repository;

    public ProjectService(GitLabRepository repository) {
        this.repository = repository;
    }

    public List<Project> getAllProjects(String search, Integer perPage, Integer page) {
        Map<String, String> params = new HashMap<>();
        if (search != null && !search.isEmpty()) {
            params.put("search", search);
        }
        if (perPage != null) {
            params.put("per_page", String.valueOf(perPage));
        }
        if (page != null) {
            params.put("page", String.valueOf(page));
        }
        return repository.findAllProjects(params.isEmpty() ? null : params);
    }

    public Project getProjectById(Long projectId) {
        if (projectId == null || projectId <= 0) {
            throw new IllegalArgumentException("Invalid project ID");
        }
        return repository.findProjectById(projectId);
    }

    public Project createProject(ProjectCreateDto projectData) {
        if (projectData.getName() == null || projectData.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Project name is required");
        }
        return repository.createProject(projectData);
    }

    public Project updateProject(Long projectId, ProjectUpdateDto projectData) {
        if (projectId == null || projectId <= 0) {
            throw new IllegalArgumentException("Invalid project ID");
        }
        return repository.updateProject(projectId, projectData);
    }

    public void deleteProject(Long projectId) {
        if (projectId == null || projectId <= 0) {
            throw new IllegalArgumentException("Invalid project ID");
        }
        repository.deleteProject(projectId);
    }
}

