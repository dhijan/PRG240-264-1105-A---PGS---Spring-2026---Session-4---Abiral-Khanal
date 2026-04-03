package com.example.service;

import com.example.dao.EmployeeDAO;
import com.example.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeDAO employeeDao;

    private final AtomicLong counter = new AtomicLong(1);

    public Employee signup(String username, String password, String name, String email,
                           String contactNumber, String position) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) return null;
        Employee emp = new Employee(username.trim(), password, name, email, contactNumber, position);
        return employeeDao.save(emp);
    }

    public Employee authenticate(String username, String password) {
        if (username == null || password == null) return null;
        Employee emp = employeeDao.findByUsername(username.trim());
        if (emp == null) return null;
        return emp.getPassword().equals(password) ? emp : null;
    }

    public Employee addEmployee(String name, String email, String contactNumber, String position) {
        String base = name == null ? "emp" : name.toLowerCase().replaceAll("\\s+", "");
        String username = base + counter.getAndIncrement();
        Employee emp = new Employee(username, null, name, email, contactNumber, position);
        employeeDao.save(emp);
        return emp;
    }

    public List<Employee> getAllEmployees() {
        return employeeDao.findAll();
    }

    public Employee getByUsername(String username) {
        if (username == null) return null;
        return employeeDao.findByUsername(username);
    }

    public Employee updateEmployee(String username, String name, String email,
                                   String contactNumber, String position) {
        if (username == null) return null;
        Employee emp = employeeDao.findByUsername(username);
        if (emp == null) return null;
        if (name != null && !name.isBlank()) emp.setName(name);
        if (email != null && !email.isBlank()) emp.setEmail(email);
        if (contactNumber != null && !contactNumber.isBlank()) emp.setContactNumber(contactNumber);
        if (position != null && !position.isBlank()) emp.setPosition(position);
        return emp;
    }

    public boolean deleteEmployee(String username) {
        if (username == null) return false;
        return employeeDao.delete(username);
    }

    public Employee registerEmployee(String name, String email, String contactNumber, String position) {
        return addEmployee(name, email, contactNumber, position);
    }
}
