package com.example.controller;

import com.example.model.Employee;
import com.example.model.Product;
import com.example.service.EmployeeService;
import com.example.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/employee")
public class EmployeeWebController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private ProductService productService;

    @GetMapping("/login")
    public String showEmployeeLogin() {
        return "employeeLogin";
    }

    @PostMapping("/login")
    public String employeeLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {
        Employee employee = employeeService.authenticate(username, password);
        if (employee == null) {
            model.addAttribute("error", "Invalid employee username or password.");
            model.addAttribute("enteredUsername", username);
            return "employeeLogin";
        }
        session.setAttribute("loggedInEmployee", employee);
        return "redirect:/employee/dashboard";
    }

    @GetMapping("/dashboard")
    public String showDashboard(@RequestParam(value = "section", required = false) String section,
                                HttpSession session,
                                Model model) {
        Employee employee = (Employee) session.getAttribute("loggedInEmployee");
        if (employee == null) {
            return "redirect:/employee/login";
        }
        model.addAttribute("loggedInEmployee", employee);
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("activeSection", section == null ? "dashboard" : section);
        return "employeeDashboard";
    }

    @PostMapping("/products/add")
    public String addProduct(
            @RequestParam("name") String name,
            @RequestParam(value = "tagline", required = false) String tagline,
            @RequestParam(value = "price", required = false) Integer price,
            @RequestParam(value = "imageUrl", required = false) String imageUrl,
            @RequestParam(value = "notes", required = false) String notes,
            @RequestParam(value = "productImage", required = false) MultipartFile productImage,
            HttpServletRequest request,
            HttpSession session) {
        Employee employee = (Employee) session.getAttribute("loggedInEmployee");
        if (employee == null) {
            return "redirect:/employee/login";
        }

        String selectedImage = resolveImageUrl(productImage, imageUrl, request);
        Product product = new Product(0, name, price == null ? 0 : price, notes, tagline, selectedImage);
        productService.saveProduct(product);
        return "redirect:/employee/dashboard?section=products";
    }

    @PostMapping("/products/delete")
    public String deleteProduct(@RequestParam("id") Integer id, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("loggedInEmployee");
        if (employee == null) {
            return "redirect:/employee/login";
        }
        if (id != null) {
            productService.deleteProduct(id);
        }
        return "redirect:/employee/dashboard?section=products";
    }

    @PostMapping("/employees/add")
    public String addEmployee(
            @RequestParam("name") String name,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "contactNumber", required = false) String contactNumber,
            @RequestParam(value = "position", required = false) String position,
            HttpSession session) {
        Employee employee = (Employee) session.getAttribute("loggedInEmployee");
        if (employee == null) {
            return "redirect:/employee/login";
        }
        if (name != null && !name.isBlank()) {
            employeeService.addEmployee(name, email, contactNumber, position);
        }
        return "redirect:/employee/dashboard?section=employees";
    }

    @PostMapping("/employees/delete")
    public String deleteEmployee(@RequestParam("username") String username, HttpSession session) {
        Employee employee = (Employee) session.getAttribute("loggedInEmployee");
        if (employee == null) {
            return "redirect:/employee/login";
        }
        if (username != null && !username.isBlank()) {
            employeeService.deleteEmployee(username);
        }
        return "redirect:/employee/dashboard?section=employees";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("loggedInEmployee");
        return "redirect:/employee/login";
    }

    private String resolveImageUrl(MultipartFile productImage, String imageUrl, HttpServletRequest request) {
        if (productImage != null && !productImage.isEmpty()) {
            try {
                String uploadsDir = request.getServletContext().getRealPath("/uploads");
                if (uploadsDir == null) {
                    return imageUrl != null && !imageUrl.isBlank() ? imageUrl.trim() : "https://via.placeholder.com/420x280?text=No+Image";
                }
                File uploadFolder = new File(uploadsDir);
                if (!uploadFolder.exists()) {
                    uploadFolder.mkdirs();
                }
                String original = Paths.get(productImage.getOriginalFilename() == null ? "image" : productImage.getOriginalFilename()).getFileName().toString();
                String fileName = UUID.randomUUID().toString() + "_" + original.replaceAll("[^a-zA-Z0-9._-]", "_");
                File saved = new File(uploadFolder, fileName);
                productImage.transferTo(saved);
                return request.getContextPath() + "/uploads/" + fileName;
            } catch (IOException ignored) {
            }
        }
        if (imageUrl != null && !imageUrl.isBlank()) {
            return imageUrl.trim();
        }
        return "https://via.placeholder.com/420x280?text=No+Image";
    }
}
