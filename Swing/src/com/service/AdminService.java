package com.service;

import java.sql.Connection;

import com.dao.AdminDao;
import com.dao.ConnectionUtil;

public class AdminService {
    private AdminDao adminDao;
    public AdminService(AdminDao adminDao) { this.adminDao = adminDao; }

    public boolean login(String username, String password) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return adminDao.validate(con, username, password);
        }
    }
}
