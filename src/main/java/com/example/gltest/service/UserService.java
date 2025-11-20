package com.example.gltest.service;

import com.example.gltest.model.User;
import com.example.gltest.model.dto.UserCreateDto;
import com.example.gltest.model.dto.UserUpdateDto;
import com.example.gltest.repository.GitLabRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private final GitLabRepository repository;

    public UserService(GitLabRepository repository) {
        this.repository = repository;
    }

    public User getCurrentUser() {
        return repository.findCurrentUser();
    }

    public User getUserById(Long userId) {
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }
        return repository.findUserById(userId);
    }

    public List<User> getAllUsers(String search, Integer perPage, Integer page) {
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
        return repository.findAllUsers(params.isEmpty() ? null : params);
    }

    public User createUser(UserCreateDto userData) {
        if (userData.getEmail() == null || userData.getEmail().trim().isEmpty() ||
            userData.getUsername() == null || userData.getUsername().trim().isEmpty() ||
            userData.getName() == null || userData.getName().trim().isEmpty() ||
            userData.getPassword() == null || userData.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("Email, username, name, and password are required");
        }
        return repository.createUser(userData);
    }

    public User updateUser(Long userId, UserUpdateDto userData) {
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }
        return repository.updateUser(userId, userData);
    }

    public void deleteUser(Long userId) {
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }
        repository.deleteUser(userId);
    }
}

