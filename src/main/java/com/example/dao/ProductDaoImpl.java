package com.example.dao;

import com.example.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class ProductDaoImpl implements ProductDao {

    private final List<Product> store = new CopyOnWriteArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(5);

    public ProductDaoImpl() {
        store.add(new Product(1, "Noir Edge", 2500, "Smoky Amber, Dark Leather, Black Pepper", "Smoky amber and black pepper", "https://via.placeholder.com/420x280?text=Noir+Edge"));
        store.add(new Product(2, "Fresh Drift", 2200, "Citrus Burst, Sea Breeze, White Musk", "Bright citrus for every day", "https://via.placeholder.com/420x280?text=Fresh+Drift"));
        store.add(new Product(3, "Urban Oud", 3500, "Royal Oud, Saffron, Sandalwood", "Rich oud with warm spices", "https://via.placeholder.com/420x280?text=Urban+Oud"));
        store.add(new Product(4, "Vanilla Steel", 2800, "Warm Vanilla, Cedarwood, Tonka Bean", "Sweet smoky elegance", "https://via.placeholder.com/420x280?text=Vanilla+Steel"));
        store.add(new Product(5, "Mint Charge", 1800, "Fresh Mint, Eucalyptus, Green Tea", "Cool mint for crisp energy", "https://via.placeholder.com/420x280?text=Mint+Charge"));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store);
    }

    @Override
    public Product findById(int id) {
        return store.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    @Override
    public Product save(Product product) {
        if (product == null) return null;
        if (product.getId() <= 0) {
            product.setId(idCounter.incrementAndGet());
            store.add(product);
            return product;
        }

        for (int i = 0; i < store.size(); i++) {
            if (store.get(i).getId() == product.getId()) {
                store.set(i, product);
                return product;
            }
        }
        store.add(product);
        return product;
    }

    @Override
    public boolean delete(int id) {
        return store.removeIf(p -> p.getId() == id);
    }
}
