package br.com.thorncrown.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {
    private static final String URL = System.getenv().getOrDefault("TC_DB_URL", "jdbc:mysql://localhost:3306/db_thorn_crown?useSSL=false&serverTimezone=UTC");
    private static final String USER = System.getenv().getOrDefault("TC_DB_USER", "root");
    private static final String PASS = System.getenv().getOrDefault("TC_DB_PASS", "");

    private DatabaseConnection() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
