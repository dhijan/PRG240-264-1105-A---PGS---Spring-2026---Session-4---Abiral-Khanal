package com.example.dao;

import com.example.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {

    private final Map<String, Employee> store = new ConcurrentHashMap<>();

    public EmployeeDAOImpl() {
        store.put("admin",
            new Employee("admin", "admin123", "Store Admin", "admin@noirscent.com", "9800000000", "Manager"));
    }

    @Override
    public Employee save(Employee emp) {
        if (emp.getUsername() == null) return null;
        String key = emp.getUsername().trim().toLowerCase();
        return store.putIfAbsent(key, emp) == null ? emp : null;
    }

    @Override
    public Employee findByUsername(String username) {
        if (username == null) return null;
        return store.get(username.trim().toLowerCase());
    }

    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public boolean delete(String username) {
        if (username == null) return false;
        return store.remove(username.trim().toLowerCase()) != null;
    }
}
