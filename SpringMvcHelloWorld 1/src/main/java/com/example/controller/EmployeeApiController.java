package com.example.controller;

import com.example.dto.AddEmployeeRequestDTO;
import com.example.dto.EmployeeResponseDTO;
import com.example.dto.UpdateEmployeeRequestDTO;
import com.example.model.Employee;
import com.example.service.EmployeeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employees")
public class EmployeeApiController {

    @Autowired private EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<?> getAllEmployees(HttpSession session) {
        if (session.getAttribute("loggedInEmployee") == null) return error(401, "Employee login required");
        List<EmployeeResponseDTO> list = employeeService.getAllEmployees().stream()
                .map(EmployeeResponseDTO::from).collect(Collectors.toList());
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("employees", list);
        return ResponseEntity.ok(res);
    }

    @PostMapping
    public ResponseEntity<?> addEmployee(@RequestBody AddEmployeeRequestDTO dto, HttpSession session) {
        if (session.getAttribute("loggedInEmployee") == null) return error(401, "Employee login required");
        if (dto.getName() == null || dto.getName().isBlank()) return error(400, "Name is required");
        Employee emp = employeeService.addEmployee(dto.getName(), dto.getEmail(),
                dto.getContactNumber(), dto.getPosition());
        return ResponseEntity.status(201).body(EmployeeResponseDTO.from(emp));
    }

    @PutMapping("/{username}")
    public ResponseEntity<?> updateEmployee(@PathVariable("username") String username,
                                             @RequestBody UpdateEmployeeRequestDTO dto, HttpSession session) {
        if (session.getAttribute("loggedInEmployee") == null) return error(401, "Employee login required");
        Employee emp = employeeService.updateEmployee(username, dto.getName(), dto.getEmail(),
                dto.getContactNumber(), dto.getPosition());
        if (emp == null) return error(404, "Employee not found");
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "Employee updated");
        res.put("employee", EmployeeResponseDTO.from(emp));
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{username}")
    public ResponseEntity<?> deleteEmployee(@PathVariable("username") String username, HttpSession session) {
        if (session.getAttribute("loggedInEmployee") == null) return error(401, "Employee login required");
        if (!employeeService.deleteEmployee(username)) return error(404, "Employee not found");
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "Employee deleted"); res.put("username", username);
        return ResponseEntity.ok(res);
    }

    private ResponseEntity<Map<String, Object>> error(int status, String message) {
        Map<String, Object> res = new HashMap<>();
        res.put("status", "error"); res.put("message", message);
        return ResponseEntity.status(status).body(res);
    }
}
