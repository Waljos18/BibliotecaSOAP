package com.idat.dao;

import com.idat.model.Prestamo;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PrestamoDAO {
    
    public boolean realizarPrestamo(Prestamo prestamo) throws SQLException {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            
            // Verificar disponibilidad del libro
            String checkSql = "SELECT cantidad_disponible FROM libros WHERE codigo = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setInt(1, prestamo.getCodigoLibro());
            ResultSet rs = checkStmt.executeQuery();
            
            if (!rs.next() || rs.getInt("cantidad_disponible") <= 0) {
                conn.rollback();
                return false;
            }
            
            // Insertar préstamo
            String insertSql = "INSERT INTO prestamos (codigo_usuario, codigo_libro, fecha_prestamo, " +
                              "fecha_devolucion_esperada, estado) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertSql);
            insertStmt.setInt(1, prestamo.getCodigoUsuario());
            insertStmt.setInt(2, prestamo.getCodigoLibro());
            insertStmt.setTimestamp(3, new Timestamp(prestamo.getFechaPrestamo().getTime()));
            insertStmt.setDate(4, new java.sql.Date(prestamo.getFechaDevolucionEsperada().getTime()));
            insertStmt.setString(5, prestamo.getEstado());
            insertStmt.executeUpdate();
            
            // Actualizar cantidad disponible
            String updateSql = "UPDATE libros SET cantidad_disponible = cantidad_disponible - 1 WHERE codigo = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setInt(1, prestamo.getCodigoLibro());
            updateStmt.executeUpdate();
            
            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }
    
    public boolean devolverPrestamo(Integer idPrestamo) throws SQLException {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            
            // Obtener información del préstamo
            String selectSql = "SELECT codigo_libro FROM prestamos WHERE id = ?";
            PreparedStatement selectStmt = conn.prepareStatement(selectSql);
            selectStmt.setInt(1, idPrestamo);
            ResultSet rs = selectStmt.executeQuery();
            
            if (!rs.next()) {
                conn.rollback();
                return false;
            }
            
            int codigoLibro = rs.getInt("codigo_libro");
            
            // Actualizar préstamo
            String updatePrestamoSql = "UPDATE prestamos SET estado = 'DEVUELTO', fecha_devolucion = NOW() WHERE id = ?";
            PreparedStatement updatePrestamoStmt = conn.prepareStatement(updatePrestamoSql);
            updatePrestamoStmt.setInt(1, idPrestamo);
            updatePrestamoStmt.executeUpdate();
            
            // Actualizar cantidad disponible del libro
            String updateLibroSql = "UPDATE libros SET cantidad_disponible = cantidad_disponible + 1 WHERE codigo = ?";
            PreparedStatement updateLibroStmt = conn.prepareStatement(updateLibroSql);
            updateLibroStmt.setInt(1, codigoLibro);
            updateLibroStmt.executeUpdate();
            
            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }
    
    public List<Prestamo> listarPorUsuario(Integer codigoUsuario) throws SQLException {
        List<Prestamo> prestamos = new ArrayList<>();
        String sql = "SELECT * FROM prestamos WHERE codigo_usuario = ? ORDER BY fecha_prestamo DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, codigoUsuario);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                prestamos.add(mapResultSetToPrestamo(rs));
            }
        }
        return prestamos;
    }
    
    public List<Prestamo> listarActivos() throws SQLException {
        List<Prestamo> prestamos = new ArrayList<>();
        String sql = "SELECT * FROM prestamos WHERE estado = 'ACTIVO' ORDER BY fecha_prestamo DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                prestamos.add(mapResultSetToPrestamo(rs));
            }
        }
        return prestamos;
    }
    
    private Prestamo mapResultSetToPrestamo(ResultSet rs) throws SQLException {
        Prestamo prestamo = new Prestamo();
        prestamo.setId(rs.getInt("id"));
        prestamo.setCodigoUsuario(rs.getInt("codigo_usuario"));
        prestamo.setCodigoLibro(rs.getInt("codigo_libro"));
        
        Timestamp fechaPrestamo = rs.getTimestamp("fecha_prestamo");
        if (fechaPrestamo != null) {
            prestamo.setFechaPrestamo(new Date(fechaPrestamo.getTime()));
        }
        
        Timestamp fechaDevolucion = rs.getTimestamp("fecha_devolucion");
        if (fechaDevolucion != null) {
            prestamo.setFechaDevolucion(new Date(fechaDevolucion.getTime()));
        }
        
        Date fechaDevolucionEsperada = rs.getDate("fecha_devolucion_esperada");
        if (fechaDevolucionEsperada != null) {
            prestamo.setFechaDevolucionEsperada(fechaDevolucionEsperada);
        }
        
        prestamo.setEstado(rs.getString("estado"));
        prestamo.setMulta(rs.getInt("multa"));
        return prestamo;
    }
}

