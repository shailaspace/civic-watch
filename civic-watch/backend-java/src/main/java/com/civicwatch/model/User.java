package com.civicwatch.model;

public abstract class User {
    private final String id;
    private final String nama;
    private final String email;
    private final String password;

    public User(String id, String nama, String email, String password) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return email;
    }

    public boolean login(String email, String password) {
        return this.email.equals(email)
                && this.password.equals(password);
    }

    public abstract String getRole();
}