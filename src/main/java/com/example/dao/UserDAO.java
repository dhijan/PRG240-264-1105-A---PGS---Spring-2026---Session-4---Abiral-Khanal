package com.example.dao;

import com.example.model.User;
import java.util.List;

public interface UserDAO {
    User save(User user);
    User findByUsername(String username);
    List<User> findAll();
    boolean delete(String username);
}
