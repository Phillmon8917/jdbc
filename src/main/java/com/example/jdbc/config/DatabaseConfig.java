package com.example.jdbc.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConfig {
    public static final String URL = "pass your connection url";
    public static final String USERNAME = "pass your username";
    public static final String PASSWORD = "pass your password";

    private DatabaseConfig() {
    }

    public static Connection openConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
