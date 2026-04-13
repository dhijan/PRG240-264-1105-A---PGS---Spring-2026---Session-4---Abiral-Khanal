package com.example.dao;

import com.example.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserDAOImpl implements UserDAO {

    private final Map<String, User> store = new ConcurrentHashMap<>();

    public UserDAOImpl() {
        store.put("user",  new User("user",  "user123", "Demo User",  "user@example.com"));
        store.put("admin", new User("admin", "admin123", "Admin User", "admin@example.com"));
        store.put("test",  new User("test",  "test123",  "Test User",  "test@example.com"));
    }

    @Override
    public User save(User user) {
        if (user.getUsername() == null) return null;
        String key = user.getUsername().trim().toLowerCase();
        return store.putIfAbsent(key, user) == null ? user : null;
    }

    @Override
    public User findByUsername(String username) {
        if (username == null) return null;
        return store.get(username.trim().toLowerCase());
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public boolean delete(String username) {
        if (username == null) return false;
        return store.remove(username.trim().toLowerCase()) != null;
    }
}
