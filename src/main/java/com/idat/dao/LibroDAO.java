package com.idat.dao;

import com.idat.model.Libro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {
    
    public Libro buscarPorCodigo(Integer codigo) throws SQLException {
        String sql = "SELECT * FROM libros WHERE codigo = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToLibro(rs);
            }
            return null;
        }
    }
    
    public List<Libro> listarTodos() throws SQLException {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM libros ORDER BY titulo";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                libros.add(mapResultSetToLibro(rs));
            }
        }
        return libros;
    }
    
    public boolean actualizarCantidadDisponible(Integer codigo, Integer cantidad) throws SQLException {
        String sql = "UPDATE libros SET cantidad_disponible = ? WHERE codigo = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, cantidad);
            stmt.setInt(2, codigo);
            return stmt.executeUpdate() > 0;
        }
    }
    
    public boolean existeLibro(Integer codigo) throws SQLException {
        String sql = "SELECT COUNT(*) FROM libros WHERE codigo = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            return false;
        }
    }
    
    private Libro mapResultSetToLibro(ResultSet rs) throws SQLException {
        Libro libro = new Libro();
        libro.setCodigo(rs.getInt("codigo"));
        libro.setTitulo(rs.getString("titulo"));
        libro.setAutor(rs.getString("autor"));
        libro.setIsbn(rs.getString("isbn"));
        libro.setCantidadDisponible(rs.getInt("cantidad_disponible"));
        libro.setCantidadTotal(rs.getInt("cantidad_total"));
        libro.setCategoria(rs.getString("categoria"));
        return libro;
    }
}

