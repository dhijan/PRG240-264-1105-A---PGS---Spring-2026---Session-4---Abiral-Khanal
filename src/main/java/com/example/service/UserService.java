package com.example.service;

import com.example.dao.UserDAO;
import com.example.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserDAO userDao;

    public User registerUser(String username, String password, String name, String email) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) return null;
        User user = new User(username.trim(), password, name, email);
        return userDao.save(user);
    }

    public User registerUser(String username, String password) {
        return registerUser(username, password, null, null);
    }

    public User authenticateUser(String username, String password) {
        if (username == null || password == null) return null;
        User user = userDao.findByUsername(username.trim());
        if (user == null) return null;
        return user.getPassword().equals(password) ? user : null;
    }

    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    public User getByUsername(String username) {
        if (username == null) return null;
        return userDao.findByUsername(username);
    }

    public User updateUser(String username, String name, String email) {
        if (username == null) return null;
        User user = userDao.findByUsername(username);
        if (user == null) return null;
        if (name != null && !name.isBlank()) user.setName(name);
        if (email != null && !email.isBlank()) user.setEmail(email);
        return user;
    }

    public boolean deleteUser(String username) {
        if (username == null) return false;
        return userDao.delete(username);
    }
}
