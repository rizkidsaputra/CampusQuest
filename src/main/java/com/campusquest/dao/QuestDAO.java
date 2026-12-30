package com.campusquest.dao;
import com.campusquest.model.*;
import com.campusquest.enums.*;
import java.sql.*;
import java.util.*;

public class QuestDAO {
    public ArrayList<Quest> findAll(Connection c, List<User> users) throws SQLException {
        Map<Integer,User> byId = new HashMap<>(); users.forEach(u->byId.put(u.getId(),u));
        ArrayList<Quest> result = new ArrayList<>();
        try (PreparedStatement s=c.prepareStatement("SELECT * FROM quests ORDER BY id"); ResultSet r=s.executeQuery()) {
            while(r.next()) result.add(new Quest(r.getInt("id"), (Asdos)byId.get(r.getInt("creator_id")), r.getString("title"),
                r.getString("description"), Difficulty.valueOf(r.getString("difficulty")), Jdbc.instant(r,"deadline_at"),
                Skill.valueOf(r.getString("pbo_skill")), Skill.valueOf(r.getString("adventurer_skill")),r.getBoolean("active")));
        }
        return result;
    }
    public int insert(Connection c, Quest q) throws SQLException {
        try (PreparedStatement s=c.prepareStatement("INSERT INTO quests(creator_id,title,description,difficulty,deadline_at,pbo_skill,adventurer_skill,active) VALUES (?,?,?,?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS)) {
            bind(s,q); s.executeUpdate(); return Jdbc.generatedId(s);
        }
    }
    public void update(Connection c, Quest q) throws SQLException {
        try (PreparedStatement s=c.prepareStatement("UPDATE quests SET creator_id=?,title=?,description=?,difficulty=?,deadline_at=?,pbo_skill=?,adventurer_skill=?,active=? WHERE id=?")) {
            bind(s,q); s.setInt(9,q.getId()); Jdbc.requireOne(s.executeUpdate());
        }
    }
    private void bind(PreparedStatement s, Quest q) throws SQLException {
        s.setInt(1,q.getCreator().getId()); s.setString(2,q.getTitle()); s.setString(3,q.getDescription());
        s.setString(4,q.getDifficulty().name()); Jdbc.instant(s,5,q.getDeadlineAt()); s.setString(6,q.getPboSkill().name());
        s.setString(7,q.getAdventurerSkill().name()); s.setBoolean(8,q.isActive());
    }
    public void delete(Connection c, int id) throws SQLException {
        try(PreparedStatement s=c.prepareStatement("DELETE FROM quests WHERE id=?")) { s.setInt(1,id); Jdbc.requireOne(s.executeUpdate()); }
    }
}
