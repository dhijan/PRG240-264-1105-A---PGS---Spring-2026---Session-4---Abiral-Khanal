package com.example.dao;

import com.example.model.Employee;
import java.util.List;

public interface EmployeeDAO {
    Employee save(Employee emp);
    Employee findByUsername(String username);
    List<Employee> findAll();
    boolean delete(String username);
}
