package com.example.controller;

import com.example.dto.UpdateUserRequestDTO;
import com.example.dto.UserResponseDTO;
import com.example.model.User;
import com.example.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserApiController {

    @Autowired private UserService userService;

    @GetMapping
    public ResponseEntity<?> getAllUsers(HttpSession session) {
        if (session.getAttribute("loggedInEmployee") == null) return error(401, "Employee login required");
        List<UserResponseDTO> list = userService.getAllUsers().stream()
                .map(UserResponseDTO::from).collect(Collectors.toList());
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("users", list);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{username}")
    public ResponseEntity<?> getUser(@PathVariable("username") String username, HttpSession session) {
        if (session.getAttribute("loggedInEmployee") == null) return error(401, "Employee login required");
        User user = userService.getByUsername(username);
        if (user == null) return error(404, "User not found");
        return ResponseEntity.ok(UserResponseDTO.from(user));
    }

    @PutMapping("/{username}")
    public ResponseEntity<?> updateUser(@PathVariable("username") String username,
                                        @RequestBody UpdateUserRequestDTO dto, HttpSession session) {
        if (session.getAttribute("loggedInEmployee") == null) return error(401, "Employee login required");
        User user = userService.updateUser(username, dto.getName(), dto.getEmail());
        if (user == null) return error(404, "User not found");
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "User updated");
        res.put("user", UserResponseDTO.from(user));
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{username}")
    public ResponseEntity<?> deleteUser(@PathVariable("username") String username, HttpSession session) {
        if (session.getAttribute("loggedInEmployee") == null) return error(401, "Employee login required");
        if (!userService.deleteUser(username)) return error(404, "User not found");
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "User deleted"); res.put("username", username);
        return ResponseEntity.ok(res);
    }

    private ResponseEntity<Map<String, Object>> error(int status, String message) {
        Map<String, Object> res = new HashMap<>();
        res.put("status", "error"); res.put("message", message);
        return ResponseEntity.status(status).body(res);
    }
}
