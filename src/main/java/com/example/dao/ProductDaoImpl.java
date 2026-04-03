package com.example.dao;

import com.example.model.Product;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class ProductDaoImpl implements ProductDao {

    private final List<Product> store = Arrays.asList(
        new Product(1, "Noir Edge",     2500, "Smoky Amber, Dark Leather, Black Pepper"),
        new Product(2, "Fresh Drift",   2200, "Citrus Burst, Sea Breeze, White Musk"),
        new Product(3, "Urban Oud",     3500, "Royal Oud, Saffron, Sandalwood"),
        new Product(4, "Vanilla Steel", 2800, "Warm Vanilla, Cedarwood, Tonka Bean"),
        new Product(5, "Mint Charge",   1800, "Fresh Mint, Eucalyptus, Green Tea")
    );

    @Override
    public List<Product> findAll() {
        return store;
    }

    @Override
    public Product findById(int id) {
        return store.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
}
