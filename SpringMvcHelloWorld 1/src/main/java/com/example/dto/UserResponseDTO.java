package com.example.dto;

import com.example.model.User;

public class UserResponseDTO {
    private String username;
    private String name;
    private String email;

    public UserResponseDTO(String username, String name, String email) {
        this.username = username;
        this.name = name;
        this.email = email;
    }

    public static UserResponseDTO from(User user) {
        return new UserResponseDTO(user.getUsername(), user.getName(), user.getEmail());
    }

    public String getUsername() { return username; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}
