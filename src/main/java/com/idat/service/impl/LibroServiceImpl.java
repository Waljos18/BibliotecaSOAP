package com.idat.service.impl;

import com.idat.dao.LibroDAO;
import com.idat.model.Libro;
import com.idat.service.LibroService;
import java.sql.SQLException;
import java.util.List;

public class LibroServiceImpl implements LibroService {
    
    private LibroDAO libroDAO = new LibroDAO();
    
    @Override
    public Libro buscarLibro(Integer codigo) {
        try {
            return libroDAO.buscarPorCodigo(codigo);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Libro> listarLibros() {
        try {
            return libroDAO.listarTodos();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean actualizarDisponibilidad(Integer codigo, Integer cantidad) {
        try {
            return libroDAO.actualizarCantidadDisponible(codigo, cantidad);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

