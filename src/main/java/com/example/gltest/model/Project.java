package com.example.gltest.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Project {
    private Long id;
    private String name;
    private String description;
    
    @JsonProperty("web_url")
    private String webUrl;
    
    private String path;
    
    @JsonProperty("path_with_namespace")
    private String pathWithNamespace;
    
    @JsonProperty("created_at")
    private String createdAt;
    
    @JsonProperty("updated_at")
    private String updatedAt;
    
    @JsonProperty("default_branch")
    private String defaultBranch;
    
    private String visibility;
    
    private Namespace namespace;
    
    @Data
    public static class Namespace {
        private Long id;
        private String name;
        private String path;
        private String kind;
    }
}

