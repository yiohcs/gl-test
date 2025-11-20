package com.example.gltest.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class User {
    private Long id;
    private String username;
    private String name;
    private String email;
    
    @JsonProperty("avatar_url")
    private String avatarUrl;
    
    @JsonProperty("created_at")
    private String createdAt;
    
    private String bio;
    private String location;
    
    @JsonProperty("website_url")
    private String websiteUrl;
    
    @JsonProperty("public_email")
    private String publicEmail;
    
    private String skype;
    private String linkedin;
    private String twitter;
    private String organization;
}

