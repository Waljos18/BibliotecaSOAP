package com.idat.listener;

import com.idat.dao.DatabaseConnection;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.Connection;

@WebListener
public class AppInitializer implements ServletContextListener {
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("=== Inicializando Aplicación Biblioteca ===");
        
        try {
            // Verificar conexión a la base de datos
            System.out.println("Verificando conexión a la base de datos...");
            Connection conn = DatabaseConnection.getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("✓ Conexión a la base de datos exitosa");
                conn.close();
            }
        } catch (Exception e) {
            System.err.println("✗ ERROR: No se pudo conectar a la base de datos");
            System.err.println("  Mensaje: " + e.getMessage());
            System.err.println("  Causa: " + (e.getCause() != null ? e.getCause().getMessage() : "N/A"));
            e.printStackTrace();
            
            System.err.println("\n=== INSTRUCCIONES PARA RESOLVER ===");
            System.err.println("1. Verificar que MySQL esté ejecutándose");
            System.err.println("2. Verificar credenciales en DatabaseConnection.java");
            System.err.println("3. Verificar que la base de datos 'biblioteca_db' exista");
            System.err.println("4. Ejecutar el script: database/biblioteca.sql");
        }
        
        System.out.println("=== Inicialización completada ===\n");
    }
    
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("=== Cerrando Aplicación Biblioteca ===");
        DatabaseConnection.closeDataSource();
        System.out.println("=== Aplicación cerrada ===\n");
    }
}

