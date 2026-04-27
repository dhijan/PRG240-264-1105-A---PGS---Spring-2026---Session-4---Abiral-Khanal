package com.example.controller;

import com.example.model.User;
import com.example.service.UserService;
import jakarta.servlet.http.HttpSession;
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

        return "redirect:/login";
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model,
            HttpSession session) {

        User user = userService.authenticateUser(username, password);
        if (user == null) {
            model.addAttribute("error", "Invalid username or password.");
            model.addAttribute("enteredUsername", username);
            return "login";
        }

        session.setAttribute("loggedInUser", user);
        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
