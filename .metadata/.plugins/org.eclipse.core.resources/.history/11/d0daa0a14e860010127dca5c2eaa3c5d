package com.service;

import com.dao.ConnectionUtil;
import com.dao.SettingsDao;
import com.model.Settings;

import java.sql.Connection;

public class SettingsService {
    private SettingsDao settingsDao;
    public SettingsService(SettingsDao dao) { this.settingsDao = dao; }

    public Settings get() throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            return settingsDao.getSettings(con);
        }
    }

    public void save(Settings s) throws Exception {
        try (Connection con = ConnectionUtil.getConnection()) {
            settingsDao.saveOrUpdate(con, s);
        }
    }
}
