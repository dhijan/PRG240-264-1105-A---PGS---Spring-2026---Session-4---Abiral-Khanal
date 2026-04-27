package com.example.controller;

import com.example.model.Product;
import com.example.model.User;
import com.example.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dashboard")
public class EmployeeDashboardController {

    @Autowired
    private ProductService productService;

    /**
     * Show the main employee dashboard
     */
    @GetMapping
    public String showDashboard(HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("loggedInUser", loggedInUser);
        return "dashboard";
    }

    /**
     * Show the product management page
     */
    @GetMapping("/products")
    public String showProductManagement(HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login";
        }
        
        List<Product> products = productService.getAllProducts();
        model.addAttribute("loggedInUser", loggedInUser);
        model.addAttribute("products", products);
        return "products";
    }

    /**
     * Add a new product (form submission)
     */
    @PostMapping("/products/add")
    public String addProduct(
            @RequestParam("productName") String productName,
            @RequestParam("tagline") String tagline,
            @RequestParam("price") int price,
            @RequestParam(value = "imageUrl", required = false, defaultValue = "") String imageUrl,
            @RequestParam(value = "notes", required = false, defaultValue = "") String notes,
            HttpSession session,
            Model model) {
        
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login";
        }

        try {
            Product product = new Product(0, productName, price, notes, tagline, imageUrl);
            productService.saveProduct(product);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add product: " + e.getMessage());
            List<Product> products = productService.getAllProducts();
            model.addAttribute("products", products);
            model.addAttribute("loggedInUser", loggedInUser);
            return "products";
        }

        return "redirect:/dashboard/products";
    }

    /**
     * Delete a product
     */
    @GetMapping("/products/delete/{id}")
    public String deleteProduct(
            @PathVariable("id") int productId,
            HttpSession session) {
        
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login";
        }

        try {
            productService.deleteProduct(productId);
        } catch (Exception e) {
            // Log error, but redirect anyway
        }

        return "redirect:/dashboard/products";
    }

    /**
     * Show the employees management page
     */
    @GetMapping("/employees")
    public String showEmployeeManagement(HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("loggedInUser", loggedInUser);
        return "employees";
    }
}
