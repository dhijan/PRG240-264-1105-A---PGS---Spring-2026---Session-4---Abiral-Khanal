package com.example.controller;

import com.example.model.Employee;
import com.example.model.User;
import com.example.service.EmployeeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/register")
    public String showRegistrationForm(HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser != null) {
            model.addAttribute("loggedInUser", loggedInUser);
        }
        return "employeeForm";
    }

    @PostMapping("/register")
    public String registerEmployee(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("contactNumber") String contactNumber,
            @RequestParam("position") String position,
            @RequestParam(value = "age", required = false) Integer age,
            @RequestParam(value = "address", required = false) String address,
            HttpSession session,
            Model model) {
        Employee employee = employeeService.registerEmployee(name, email, contactNumber, position);
        if (age != null) employee.setAge(age);
        if (address != null) employee.setAddress(address);
        session.setAttribute("registeredEmployee", employee);
        return "redirect:/summary";
    }

    @GetMapping("/summary")
    public String showSummary(HttpSession session, Model model) {
        Employee employee = (Employee) session.getAttribute("registeredEmployee");
        if (employee == null) {
            return "redirect:/register";
        }
        session.removeAttribute("registeredEmployee");
        model.addAttribute("employee", employee);
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser != null) {
            model.addAttribute("loggedInUser", loggedInUser);
        }
        return "employeeSummary";
    }
}
