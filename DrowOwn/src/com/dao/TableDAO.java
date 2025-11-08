package com.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.model.RestaurantTable;

public class TableDAO {

    private String URL = "jdbc:mysql://localhost:3306/project1";
    private String USER = "root";
    private String PASS = "root";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Get all tables
    public List<RestaurantTable> getAllTables() throws SQLException {
        List<RestaurantTable> tables = new ArrayList<>();
        String sql = "SELECT * FROM RestaurantTable";
        Connection con = getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            RestaurantTable table = new RestaurantTable(0, sql);
            table.setTableId(rs.getInt("tableId"));
            table.setStatus(rs.getString("status"));
            tables.add(table);
        }
        con.close();
        return tables;
    }

    // Get single table by ID
    public RestaurantTable getTableById(int tableId) throws SQLException {
        String sql = "SELECT * FROM RestaurantTable WHERE tableId = ?";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, tableId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            RestaurantTable table = new RestaurantTable(tableId, sql);
            table.setTableId(rs.getInt("tableId"));
            table.setStatus(rs.getString("status"));
            con.close();
            return table;
        }
        con.close();
        return null;
    }

    // Update table status
    public void updateTableStatus(int tableId, String status) throws SQLException {
        String sql = "UPDATE RestaurantTable SET status = ? WHERE tableId = ?";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, status);
        ps.setInt(2, tableId);
        ps.executeUpdate();
        con.close();
    }
}

