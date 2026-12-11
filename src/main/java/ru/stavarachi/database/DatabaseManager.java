package ru.stavarachi.database;

import ru.stavarachi.config.DotEnvLoader;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                DotEnvLoader.getDatabaseUrl(),
                DotEnvLoader.getDatabaseUsername(),
                DotEnvLoader.getDatabasePassword()
        );
    }
}
