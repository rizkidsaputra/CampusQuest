package com.campusquest.model;
import com.campusquest.enums.Role;
public class Mahasiswa extends User {
    private final String nim;
    public Mahasiswa(int id, String username, String passwordHash, String nim) {
        super(id, username, passwordHash);
        if (nim == null || nim.isBlank() || nim.length() > 32)
            throw new IllegalArgumentException("NIM wajib diisi, maksimal 32 karakter.");
        this.nim = nim.trim();
    }
    public String getNim() { return nim; }
    @Override public Role getRole() { return Role.MAHASISWA; }
}
