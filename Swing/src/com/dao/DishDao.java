package com.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.model.Dish;

public class DishDao {
    public void addDish(Connection con, Dish d) throws SQLException {
        String sql = "INSERT INTO Dish (name, price, category) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.setDouble(2, d.getPrice());
            ps.setString(3, d.getCategory());
            ps.executeUpdate();
        }
    }

    public void updateDish(Connection con, Dish d) throws SQLException {
        String sql = "UPDATE Dish SET name = ?, price = ?, category = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.setDouble(2, d.getPrice());
            ps.setString(3, d.getCategory());
            ps.setInt(4, d.getId());
            ps.executeUpdate();
        }
    }

    public void deleteDish(Connection con, int id) throws SQLException {
        String sql = "DELETE FROM Dish WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public Dish getById(Connection con, int id) throws SQLException {
        String sql = "SELECT * FROM Dish WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Dish(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"), rs.getString("category"));
                }
            }
        }
        return null;
    }

    public List<Dish> getAll(Connection con) throws SQLException {
        List<Dish> list = new ArrayList<>();
        String sql = "SELECT * FROM Dish ORDER BY name";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Dish(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"), rs.getString("category")));
            }
        }
        return list;
    }

    public List<Dish> searchByName(Connection con, String q) throws SQLException {
        List<Dish> list = new ArrayList<>();
        String sql = "SELECT * FROM Dish WHERE name LIKE ? ORDER BY name";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + q + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Dish(rs.getInt("id"), rs.getString("name"), rs.getDouble("price"), rs.getString("category")));
                }
            }
        }
        return list;
    }

	public List<Dish> getAll1(Connection con) {
		// TODO Auto-generated method stub
		return null;
	}
}
