package com.civicwatch.service;

import java.util.ArrayList;
import java.util.List;

import com.civicwatch.model.User;

public class AuthService {

    private final List<User> users = new ArrayList<>();

    public AuthService() {
        users.add(new com.civicwatch.model.Admin(
                "A001", "Administrator", "admin@lapor.com", "admin123"));

        users.add(new com.civicwatch.model.Reporter(
                "R001", "Pelapor", "pelapor@lapor.com", "pelapor123"));
    }

    public User login(String email, String password) {
        for (User user : users) {
            if (user.login(email, password)) {
                return user;
            }
        }

        throw new IllegalArgumentException("Email atau password salah.");
    }
}