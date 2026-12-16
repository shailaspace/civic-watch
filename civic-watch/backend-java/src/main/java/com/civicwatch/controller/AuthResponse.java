
package com.civicwatch.controller;

public class AuthResponse {

    private String id;
    private String nama;
    private String email;
    private String role;

    public AuthResponse(String id, String nama, String email, String role) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.role = role;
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

    public String getRole() {
        return role;
    }
}
