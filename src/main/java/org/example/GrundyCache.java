package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class GrundyCache {

    private static final String URL = "jdbc:postgresql://localhost:5432/gamesolver";
    private static final String USER = "gunamaydawar";

    // Returns the saved value, or empty if this position hasn't been solved yet.
    public Optional<Integer> get(String game, String positionKey) throws SQLException {
        String sql = "SELECT grundy_value FROM grundy_cache WHERE game = ? AND position_key = ?";

        try (Connection c = DriverManager.getConnection(URL, USER, "");
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, game);
            ps.setString(2, positionKey);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(rs.getInt("grundy_value"));
                }
            }
        }
        return Optional.empty();
    }

    // Saves a solved position. If it's already saved, does nothing.
    public void put(String game, String positionKey, int value) throws SQLException {
        String sql = "INSERT INTO grundy_cache (game, position_key, grundy_value) VALUES (?, ?, ?) ON CONFLICT DO NOTHING";

        try (Connection c = DriverManager.getConnection(URL, USER, "");
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, game);
            ps.setString(2, positionKey);
            ps.setInt(3, value);
            ps.executeUpdate();
        }
    }

    // Quick self-check: run this class directly.
    public static void main(String[] args) throws SQLException {
        GrundyCache cache = new GrundyCache();
        cache.put("kayles", "4,3", 2);
        System.out.println(cache.get("kayles", "4,3"));   // should print Optional[2]
        System.out.println(cache.get("kayles", "99"));    // should print Optional.empty
    }
}