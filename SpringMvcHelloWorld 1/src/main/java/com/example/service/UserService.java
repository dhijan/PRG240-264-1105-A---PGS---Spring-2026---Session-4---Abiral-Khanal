package com.example.service;

import com.example.model.User;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {

    private final Map<String, User> usersByUsername = new ConcurrentHashMap<>();

    public User registerUser(String username, String password) {
        String normalizedUsername = username == null ? "" : username.trim();
        if (normalizedUsername.isEmpty() || password == null || password.isBlank()) {
            return null;
        }

        User user = new User(normalizedUsername, password);
        User existing = usersByUsername.putIfAbsent(normalizedUsername.toLowerCase(), user);
        if (existing != null) {
            return null;
        }

        return user;
    }

    public User authenticateUser(String username, String password) {
        String normalizedUsername = username == null ? "" : username.trim();
        if (normalizedUsername.isEmpty() || password == null) {
            return null;
        }

        User user = usersByUsername.get(normalizedUsername.toLowerCase());
        if (user == null) {
            return null;
        }

        return user.getPassword().equals(password) ? user : null;
    }
}
