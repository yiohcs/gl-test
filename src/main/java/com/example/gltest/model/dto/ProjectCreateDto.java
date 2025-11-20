package com.example.gltest.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProjectCreateDto {
    @NotBlank(message = "Project name is required")
    private String name;
    
    private String description;
    private String visibility;
    
    @JsonProperty("initialize_with_readme")
    private Boolean initializeWithReadme;
}

