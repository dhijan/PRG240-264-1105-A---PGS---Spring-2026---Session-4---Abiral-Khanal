package com.example.controller;

import com.example.dto.AddToCartRequestDTO;
import com.example.dto.CartItemResponseDTO;
import com.example.model.CartItem;
import com.example.model.Product;
import com.example.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cart")
public class CartApiController {

    @Autowired private ProductService productService;

    @GetMapping
    public ResponseEntity<?> viewCart(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return error(401, "Login required");
        Map<Integer, CartItem> cart = getCart(session);
        List<CartItemResponseDTO> items = cart.values().stream()
                .map(i -> new CartItemResponseDTO(i.getProductId(), i.getName(), i.getPrice(), i.getQuantity()))
                .collect(Collectors.toList());
        int grandTotal = items.stream().mapToInt(CartItemResponseDTO::getTotal).sum();
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("status", "success"); res.put("items", items); res.put("grandTotal", grandTotal);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody AddToCartRequestDTO dto, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return error(401, "Login required");
        if (dto.getQuantity() < 1) return error(400, "Quantity must be at least 1");
        Product product = productService.getById(dto.getProductId());
        if (product == null) return error(404, "Product not found");
        Map<Integer, CartItem> cart = getCart(session);
        CartItem existing = cart.get(dto.getProductId());
        if (existing != null) existing.setQuantity(existing.getQuantity() + dto.getQuantity());
        else cart.put(dto.getProductId(), new CartItem(dto.getProductId(), product.getName(), product.getPrice(), dto.getQuantity()));
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "Item added to cart"); res.put("cartSize", cart.size());
        return ResponseEntity.ok(res);
    }

    @PostMapping("/remove")
    public ResponseEntity<?> removeFromCart(@RequestBody Map<String, Object> body, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return error(401, "Login required");
        Integer productId = asInt(body.get("productId"));
        if (productId == null) return error(400, "productId is required");
        getCart(session).remove(productId);
        Map<String, Object> res = new HashMap<>();
        res.put("status", "success"); res.put("message", "Item removed from cart");
        return ResponseEntity.ok(res);
    }

    @SuppressWarnings("unchecked")
    private Map<Integer, CartItem> getCart(HttpSession session) {
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null) { cart = new LinkedHashMap<>(); session.setAttribute("cart", cart); }
        return cart;
    }

    private Integer asInt(Object o) {
        if (o == null) return null;
        if (o instanceof Integer) return (Integer) o;
        try { return Integer.parseInt(o.toString()); } catch (NumberFormatException e) { return null; }
    }

    private ResponseEntity<Map<String, Object>> error(int status, String message) {
        Map<String, Object> res = new HashMap<>();
        res.put("status", "error"); res.put("message", message);
        return ResponseEntity.status(status).body(res);
    }
}
