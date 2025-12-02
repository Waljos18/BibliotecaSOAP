package com.idat.dao;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
    private static HikariDataSource dataSource;
    private static volatile boolean initialized = false;
    private static final Object lock = new Object();
    
    private static void initialize() {
        if (!initialized) {
            synchronized (lock) {
                if (!initialized) {
                    try {
                        HikariConfig config = new HikariConfig();
                        config.setJdbcUrl("jdbc:mysql://localhost:3306/biblioteca_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true");
                        config.setUsername("root");
                        config.setPassword("123456");
                        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
                        config.setMaximumPoolSize(10);
                        config.setMinimumIdle(5);
                        config.setConnectionTimeout(30000);
                        config.setIdleTimeout(600000);
                        config.setMaxLifetime(1800000);
                        config.setLeakDetectionThreshold(60000);
                        
                        dataSource = new HikariDataSource(config);
                        
                        // Verificar que la conexión funcione
                        try (Connection testConn = dataSource.getConnection()) {
                            if (testConn != null && !testConn.isClosed()) {
                                initialized = true;
                                System.out.println("✓ DatabaseConnection inicializado correctamente");
                                testConn.close();
                            }
                        }
                    } catch (Exception e) {
                        System.err.println("Error al inicializar DatabaseConnection: " + e.getMessage());
                        e.printStackTrace();
                        throw new RuntimeException("No se pudo inicializar la conexión a la base de datos", e);
                    }
                }
            }
        }
    }
    
    public static Connection getConnection() throws SQLException {
        if (!initialized) {
            initialize();
        }
        if (dataSource == null) {
            throw new SQLException("DataSource no está inicializado");
        }
        return dataSource.getConnection();
    }
    
    public static void closeDataSource() {
        synchronized (lock) {
            if (dataSource != null && !dataSource.isClosed()) {
                dataSource.close();
                initialized = false;
            }
        }
    }
    
    public static boolean isInitialized() {
        return initialized && dataSource != null && !dataSource.isClosed();
    }
}

