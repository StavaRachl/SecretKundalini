package ru.stavarachi.database;

import ru.stavarachi.config.DotEnvLoader;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    private final DotEnvLoader loader = new DotEnvLoader();

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                loader.getDatabaseUrl(),
                loader.getDatabaseUsername(),
                loader.getDatabasePassword()
        );
    }
}
