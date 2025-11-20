package com.example.gltest.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class UserUpdateDto {
    private String name;
    private String email;
    private String bio;
    private String location;
    
    @JsonProperty("website_url")
    private String websiteUrl;
}

