package com.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.model.RestaurantTable;

public class TableDao {

    public List<RestaurantTable> getAllTables(Connection con) throws SQLException {
        List<RestaurantTable> list = new ArrayList<>();
        String sql = "SELECT * FROM RestaurantTable";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new RestaurantTable(rs.getInt("tableId"), rs.getString("status")));
            }
        }
        return list;
    }

    public RestaurantTable getTableById(Connection con, int tableId) throws SQLException {
        String sql = "SELECT * FROM RestaurantTable WHERE tableId = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tableId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new RestaurantTable(rs.getInt("tableId"), rs.getString("status"));
            }
        }
        return null;
    }

    public void insertTable(Connection con, RestaurantTable t) throws SQLException {
        String sql = "INSERT INTO RestaurantTable (tableId, status) VALUES (?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, t.getTableId());
            ps.setString(2, t.getStatus());
            ps.executeUpdate();
        }
    }

    public void updateTableStatus(Connection con, int tableId, String status) throws SQLException {
        String sql = "UPDATE RestaurantTable SET status = ? WHERE tableId = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, tableId);
            ps.executeUpdate();
        }
    }

    public void deleteTable(Connection con, int tableId) throws SQLException {
        String sql = "DELETE FROM RestaurantTable WHERE tableId = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tableId);
            ps.executeUpdate();
        }
    }
}
