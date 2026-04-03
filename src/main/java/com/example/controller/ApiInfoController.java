package com.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class ApiInfoController {

    @GetMapping
    public ResponseEntity<?> apiInfo() {
        List<Map<String, String>> endpoints = new ArrayList<>();
        endpoints.add(e("GET",    "/api",                      "None",     "API info & endpoint list"));
        endpoints.add(e("POST",   "/api/auth/login",           "None",     "User login"));
        endpoints.add(e("POST",   "/api/auth/signup",          "None",     "User registration"));
        endpoints.add(e("POST",   "/api/auth/employee/login",  "None",     "Employee login"));
        endpoints.add(e("POST",   "/api/auth/employee/signup", "None",     "Employee registration"));
        endpoints.add(e("GET",    "/api/auth/logout",          "Any",      "Logout"));
        endpoints.add(e("GET",    "/api/products",             "None",     "List all products"));
        endpoints.add(e("GET",    "/api/products/{id}",        "None",     "Get single product"));
        endpoints.add(e("POST",   "/api/cart/add",             "User",     "Add item to cart"));
        endpoints.add(e("GET",    "/api/cart",                 "User",     "View cart"));
        endpoints.add(e("POST",   "/api/cart/remove",          "User",     "Remove item from cart"));
        endpoints.add(e("GET",    "/api/employees",            "Employee", "List all employees"));
        endpoints.add(e("POST",   "/api/employees",            "Employee", "Add new employee"));
        endpoints.add(e("PUT",    "/api/employees/{username}", "Employee", "Update employee"));
        endpoints.add(e("DELETE", "/api/employees/{username}", "Employee", "Delete employee"));
        endpoints.add(e("GET",    "/api/users",                "Employee", "List all users"));
        endpoints.add(e("GET",    "/api/users/{username}",     "Employee", "Get single user"));
        endpoints.add(e("PUT",    "/api/users/{username}",     "Employee", "Update user"));
        endpoints.add(e("DELETE", "/api/users/{username}",     "Employee", "Delete user"));

        Map<String, Object> res = new LinkedHashMap<>();
        res.put("app", "Noir Scent Store API");
        res.put("baseUrl", "http://localhost:8080/SpringMvcHelloWorld");
        res.put("endpoints", endpoints);
        return ResponseEntity.ok(res);
    }

    private Map<String, String> e(String method, String path, String auth, String desc) {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("method", method); m.put("path", path); m.put("auth", auth); m.put("description", desc);
        return m;
    }
}
