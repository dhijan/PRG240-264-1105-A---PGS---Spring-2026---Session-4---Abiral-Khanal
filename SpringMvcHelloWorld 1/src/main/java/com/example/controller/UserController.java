package com.example.controller;

import com.example.model.User;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/signup")
    public String showSignupForm() {
        return "userForm";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/signup")
    public String signupUser(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model) {

        User user = userService.registerUser(username, password);
        if (user == null) {
            model.addAttribute("error", "Username already exists or input is invalid.");
            model.addAttribute("enteredUsername", username);
            return "userForm";
        }

        model.addAttribute("user", user);
        return "userSummary";
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model) {

        User user = userService.authenticateUser(username, password);
        if (user == null) {
            model.addAttribute("error", "Invalid username or password.");
            model.addAttribute("enteredUsername", username);
            return "login";
        }

        model.addAttribute("user", user);
        return "loginSuccess";
    }
}
