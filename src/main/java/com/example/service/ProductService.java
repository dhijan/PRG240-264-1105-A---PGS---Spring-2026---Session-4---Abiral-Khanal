package com.example.service;

import com.example.dao.ProductDao;
import com.example.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductDao productDao;

    public List<Product> getAllProducts() {
        return productDao.findAll();
    }

    public Product getById(int id) {
        return productDao.findById(id);
    }

    public Product saveProduct(Product product) {
        return productDao.save(product);
    }

    public boolean deleteProduct(int id) {
        return productDao.delete(id);
    }
}
