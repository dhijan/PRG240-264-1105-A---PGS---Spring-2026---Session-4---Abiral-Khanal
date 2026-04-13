package com.example.controller;

import com.example.dto.EmployeeSignupRequestDTO;
import com.example.dto.LoginRequestDTO;
import com.example.dto.UserSignupRequestDTO;
import com.example.model.Employee;
import com.example.model.User;
import com.example.security.JwtUtil;
import com.example.service.EmployeeService;
import com.example.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthApiController {

    @Autowired private UserService userService;
    @Autowired private EmployeeService employeeService;
    @Autowired private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> userLogin(@RequestBody LoginRequestDTO dto, HttpSession session) {
        if (dto.getUsername() == null || dto.getPassword() == null)
            return error(400, "Username and password are required");
        User user = userService.authenticateUser(dto.getUsername(), dto.getPassword());
        if (user == null) return error(401, "Invalid username or password");
        session.setAttribute("loggedInUser", user);
        String token = jwtUtil.generateToken(user.getUsername());
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "Login successful");
        res.put("username", user.getUsername()); res.put("name", user.getName()); res.put("email", user.getEmail());
        res.put("token", token);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/signup")
    public ResponseEntity<?> userSignup(@RequestBody UserSignupRequestDTO dto) {
        if (dto.getUsername() == null || dto.getUsername().isBlank() ||
                dto.getPassword() == null || dto.getPassword().isBlank())
            return error(400, "Username and password are required");
        User user = userService.registerUser(dto.getUsername(), dto.getPassword(), dto.getName(), dto.getEmail());
        if (user == null) return error(409, "Username already exists");
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "User registered successfully");
        res.put("username", user.getUsername());
        return ResponseEntity.ok(res);
    }

    @PostMapping("/employee/login")
    public ResponseEntity<?> employeeLogin(@RequestBody LoginRequestDTO dto, HttpSession session) {
        if (dto.getUsername() == null || dto.getPassword() == null)
            return error(400, "Username and password are required");
        Employee emp = employeeService.authenticate(dto.getUsername(), dto.getPassword());
        if (emp == null) return error(401, "Invalid username or password");
        session.setAttribute("loggedInEmployee", emp);
        String token = jwtUtil.generateToken(emp.getUsername());
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "Employee login successful");
        res.put("username", emp.getUsername()); res.put("name", emp.getName()); res.put("position", emp.getPosition());
        res.put("token", token);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/employee/signup")
    public ResponseEntity<?> employeeSignup(@RequestBody EmployeeSignupRequestDTO dto) {
        if (dto.getUsername() == null || dto.getUsername().isBlank() ||
                dto.getPassword() == null || dto.getPassword().isBlank())
            return error(400, "Username and password are required");
        Employee emp = employeeService.signup(dto.getUsername(), dto.getPassword(), dto.getName(),
                dto.getEmail(), dto.getContactNumber(), dto.getPosition());
        if (emp == null) return error(409, "Username already exists");
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "Employee registered successfully");
        res.put("username", emp.getUsername());
        return ResponseEntity.ok(res);
    }

    @GetMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate();
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "Logged out successfully");
        return ResponseEntity.ok(res);
    }

    private ResponseEntity<Map<String, Object>> error(int status, String message) {
        Map<String, Object> res = new HashMap<>();
        res.put("status", "error"); res.put("message", message);
        return ResponseEntity.status(status).body(res);
    }
}
