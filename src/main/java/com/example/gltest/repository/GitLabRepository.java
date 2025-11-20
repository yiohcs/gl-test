package com.example.gltest.repository;

import com.example.gltest.config.GitLabConfig;
import com.example.gltest.model.Project;
import com.example.gltest.model.User;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Repository;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;
import java.util.Map;

@Repository
public class GitLabRepository {

    private final WebClient webClient;
    private final String baseUrl;

    public GitLabRepository(GitLabConfig gitLabConfig) {
        this.baseUrl = gitLabConfig.getUrl();
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl + "/api/v4")
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + gitLabConfig.getAccessToken())
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    // Project Repository Methods
    public List<Project> findAllProjects(Map<String, String> params) {
        try {
            return webClient.get()
                    .uri(uriBuilder -> {
                        var builder = uriBuilder.path("/projects");
                        if (params != null) {
                            params.forEach(builder::queryParam);
                        }
                        return builder.build();
                    })
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<List<Project>>() {})
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to fetch projects: " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }

    public Project findProjectById(Long projectId) {
        try {
            return webClient.get()
                    .uri("/projects/{id}", projectId)
                    .retrieve()
                    .bodyToMono(Project.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to fetch project " + projectId + ": " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }

    public Project createProject(Object projectData) {
        try {
            return webClient.post()
                    .uri("/projects")
                    .bodyValue(projectData)
                    .retrieve()
                    .bodyToMono(Project.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to create project: " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }

    public Project updateProject(Long projectId, Object projectData) {
        try {
            return webClient.put()
                    .uri("/projects/{id}", projectId)
                    .bodyValue(projectData)
                    .retrieve()
                    .bodyToMono(Project.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to update project " + projectId + ": " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }

    public void deleteProject(Long projectId) {
        try {
            webClient.delete()
                    .uri("/projects/{id}", projectId)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to delete project " + projectId + ": " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }

    // User Repository Methods
    public User findCurrentUser() {
        try {
            return webClient.get()
                    .uri("/user")
                    .retrieve()
                    .bodyToMono(User.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to fetch current user: " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }

    public User findUserById(Long userId) {
        try {
            return webClient.get()
                    .uri("/users/{id}", userId)
                    .retrieve()
                    .bodyToMono(User.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to fetch user " + userId + ": " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }

    public List<User> findAllUsers(Map<String, String> params) {
        try {
            return webClient.get()
                    .uri(uriBuilder -> {
                        var builder = uriBuilder.path("/users");
                        if (params != null) {
                            params.forEach(builder::queryParam);
                        }
                        return builder.build();
                    })
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<List<User>>() {})
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to fetch users: " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }

    public User createUser(Object userData) {
        try {
            return webClient.post()
                    .uri("/users")
                    .bodyValue(userData)
                    .retrieve()
                    .bodyToMono(User.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to create user: " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }

    public User updateUser(Long userId, Object userData) {
        try {
            return webClient.put()
                    .uri("/users/{id}", userId)
                    .bodyValue(userData)
                    .retrieve()
                    .bodyToMono(User.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to update user " + userId + ": " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }

    public void deleteUser(Long userId) {
        try {
            webClient.delete()
                    .uri("/users/{id}", userId)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Failed to delete user " + userId + ": " + e.getStatusCode() + " - " + e.getResponseBodyAsString(), e);
        }
    }
}

