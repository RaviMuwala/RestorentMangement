package com.Service;

import java.util.List;
import com.dao.TableDAO;
import com.model.RestaurantTable;

public class TableService {
    private TableDAO tableDAO;

    public TableService(TableDAO tableDAO) {
        this.tableDAO = tableDAO;
    }

    public List<RestaurantTable> viewTables() throws Exception {
        return tableDAO.getAllTables();
    }

    public void changeTableStatus(int tableId, String status) throws Exception {
        if (!status.equalsIgnoreCase("Available") && !status.equalsIgnoreCase("Occupied")) {
            throw new Exception("Invalid status");
        }
        tableDAO.updateTableStatus(tableId, status);
    }
}
