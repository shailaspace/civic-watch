package com.civicwatch.model;

public class Admin extends User {

    public Admin(String id, String nama, String email, String password) {
        super(id, nama, email, password);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}