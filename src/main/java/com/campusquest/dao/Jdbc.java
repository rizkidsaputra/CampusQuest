package com.campusquest.dao;
import java.sql.*;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;
final class Jdbc {
    private static final DateTimeFormatter SQL_TIME = DateTimeFormatter
        .ofPattern("uuuu-MM-dd HH:mm:ss.SSSSSS").withZone(ZoneOffset.UTC);
    private Jdbc() { }
    private static Calendar utc() { return Calendar.getInstance(TimeZone.getTimeZone("UTC")); }
    static Instant instant(ResultSet r, String column) throws SQLException {
        Timestamp t = r.getTimestamp(column, utc()); return t == null ? null : t.toInstant();
    }
    static void instant(PreparedStatement s, int index, Instant value) throws SQLException {
        if (value == null) s.setNull(index, Types.TIMESTAMP);
        // Keep TIMESTAMP(6) precision even when Connector/J identifies MariaDB as an older MySQL server.
        // The connection's session timezone is UTC; bind a UTC SQL timestamp string explicitly.
        else s.setString(index, SQL_TIME.format(value));
    }
    static int generatedId(PreparedStatement s) throws SQLException {
        try (ResultSet keys = s.getGeneratedKeys()) {
            if (!keys.next()) throw new SQLException("ID baru tidak tersedia.");
            return keys.getInt(1);
        }
    }
    static void requireOne(int count) throws SQLException {
        if (count != 1) throw new SQLException("Data tidak ditemukan atau berubah bersamaan.");
    }
}
