package com.example.controller;

import com.example.dto.ProductResponseDTO;
import com.example.model.Product;
import com.example.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductApiController {

    @Autowired private ProductService productService;

    @GetMapping
    public ResponseEntity<?> getAllProducts() {
        List<ProductResponseDTO> list = productService.getAllProducts().stream()
                .map(ProductResponseDTO::from).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable("id") int id) {
        Product p = productService.getById(id);
        if (p == null) {
            Map<String, Object> err = new HashMap<>();
            err.put("status", "error"); err.put("message", "Product not found");
            return ResponseEntity.status(404).body(err);
        }
        return ResponseEntity.ok(ProductResponseDTO.from(p));
    }
}
