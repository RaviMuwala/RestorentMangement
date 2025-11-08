package com.service;

import java.sql.Connection;
import java.util.List;

import com.dao.ConnectionUtil;
import com.dao.TableDao;
import com.model.RestaurantTable;

public class TableService {
    private TableDao tableDAO;
    public TableService(TableDao tableDAO) { this.tableDAO = tableDAO; }

    public List<RestaurantTable> viewTables() throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return tableDAO.getAllTables(con);
        } catch (Exception e) {
            throw new Exception("Error fetching tables: " + e.getMessage(), e);
        }
    }

    public void addTable(RestaurantTable t) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            if (tableDAO.getTableById(con, t.getTableId()) != null) throw new Exception("Table exists.");
            tableDAO.insertTable(con, t);
        }
    }

    public void updateTableStatus(int tableId, String status) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            if (tableDAO.getTableById(con, tableId) == null) throw new Exception("Table not found: " + tableId);
            tableDAO.updateTableStatus(con, tableId, status);
        }
    }

    public void deleteTable(int tableId) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            if (tableDAO.getTableById(con, tableId) == null) throw new Exception("Table not found: " + tableId);
            tableDAO.deleteTable(con, tableId);
        }
    }
}
