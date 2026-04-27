package com.example.dao;

import com.example.model.Product;
import java.util.List;

public interface ProductDao {
    List<Product> findAll();
    Product findById(int id);
    Product save(Product product);
    boolean delete(int id);
}
