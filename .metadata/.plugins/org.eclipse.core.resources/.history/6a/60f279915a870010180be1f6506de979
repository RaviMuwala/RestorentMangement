package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.model.Rating;

public class RatingDao {
    public void saveRating(Connection con, Rating r) throws SQLException {
        String sql = "INSERT INTO Rating (orderId, stars, feedback) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, r.getOrderId());
            ps.setInt(2, r.getStars());
            ps.setString(3, r.getFeedback());
            ps.executeUpdate();
        }
    }
}
