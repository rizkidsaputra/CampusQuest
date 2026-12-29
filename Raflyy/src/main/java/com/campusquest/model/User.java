package com.campusquest.model;

import com.campusquest.enums.Role;
/** Induk pengguna. Password selalu berupa hash BCrypt, tidak pernah plaintext. */
public abstract class User {
    private final int id;
    private final String username;
    private final String passwordHash;
    protected User(int id, String username, String passwordHash) {
        if (id < 0 || username == null || !username.matches("[a-zA-Z0-9_.-]{1,64}"))
            throw new IllegalArgumentException("Username wajib 1–64 karakter huruf, angka, titik, strip atau underscore.");
        if (passwordHash == null || !passwordHash.matches("\\$2[aby]\\$\\d{2}\\$[./A-Za-z0-9]{53}"))
            throw new IllegalArgumentException("Password harus berupa hash BCrypt.");
        this.id = id; this.username = username; this.passwordHash = passwordHash;
    }
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public abstract Role getRole();
}
