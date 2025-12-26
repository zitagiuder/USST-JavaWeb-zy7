package com.example.spring_zy7.service;

import com.example.spring_zy7.entity.User;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Service
public class UserService {
    private final Map<String, User> users = new ConcurrentHashMap<>();

    public UserService() {
        users.put("admin", new User(1, "admin", "admin123"));
        users.put("user1", new User(2, "user1", "123456"));
        users.put("user2", new User(3, "user2", "123456"));
    }

    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}
