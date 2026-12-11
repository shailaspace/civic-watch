package com.civicwatch.model;

public class Reporter extends User {

    public Reporter(String id, String nama, String email, String password) {
        super(id, nama, email, password);
    }

    @Override
    public String getRole() {
        return "REPORTER";
    }
}