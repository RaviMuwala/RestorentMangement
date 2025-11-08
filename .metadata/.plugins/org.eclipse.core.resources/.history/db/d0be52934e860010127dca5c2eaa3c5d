package com.service;

import java.sql.Connection;
import java.util.List;

import com.dao.ConnectionUtil;
import com.dao.DishDao;
import com.model.Dish;

public class DishService {
    private DishDao dishDao;
    public DishService(DishDao dishDao) { this.dishDao = dishDao; }

    public void addDish(Dish d) throws Exception {
        if (d.getName() == null || d.getName().trim().isEmpty()) throw new Exception("Dish name required");
        try (Connection con = ConnectionUtil.getConnection()) {
            dishDao.addDish(con, d);
        }
    }

    public List<Dish> getAll() throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return dishDao.getAll(con);
        }
    }

    public void update(Dish d) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            dishDao.updateDish(con, d);
        }
    }

    public void delete(int id) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            dishDao.deleteDish(con, id);
        }
    }

    public List<Dish> search(String q) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return dishDao.searchByName(con, q);
        }
    }
}
