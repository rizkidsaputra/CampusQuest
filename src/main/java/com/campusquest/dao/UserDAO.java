package com.campusquest.dao;
import com.campusquest.model.*;
import java.sql.*;
import java.util.*;

public class UserDAO {
    public ArrayList<User> findAll(Connection c) throws SQLException {
        ArrayList<User> result = new ArrayList<>();
        try (PreparedStatement s = c.prepareStatement("SELECT id, username, password_hash, role, nim FROM users ORDER BY id");
             ResultSet r = s.executeQuery()) {
            while (r.next()) {
                result.add("ASDOS".equals(r.getString("role"))
                    ? new Asdos(r.getInt("id"), r.getString("username"), r.getString("password_hash"))
                    : new Mahasiswa(r.getInt("id"), r.getString("username"), r.getString("password_hash"), r.getString("nim")));
            }
        }
        return result;
    }
    public int insert(Connection c, User user) throws SQLException {
        try (PreparedStatement s = c.prepareStatement("INSERT INTO users(username,password_hash,role,nim) VALUES (?,?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
            bind(s,user); s.executeUpdate(); return Jdbc.generatedId(s);
        }
    }
    public void update(Connection c, User user) throws SQLException {
        try (PreparedStatement s=c.prepareStatement("UPDATE users SET username=?,password_hash=?,role=?,nim=? WHERE id=?")) {
            bind(s,user); s.setInt(5,user.getId()); Jdbc.requireOne(s.executeUpdate());
        }
    }
    private void bind(PreparedStatement s, User user) throws SQLException {
        s.setString(1,user.getUsername()); s.setString(2,user.getPasswordHash()); s.setString(3,user.getRole().name());
        s.setString(4,user instanceof Mahasiswa student ? student.getNim() : null);
    }
    public void delete(Connection c, int id) throws SQLException {
        try (PreparedStatement s=c.prepareStatement("DELETE FROM users WHERE id=?")) { s.setInt(1,id); Jdbc.requireOne(s.executeUpdate()); }
    }
}
