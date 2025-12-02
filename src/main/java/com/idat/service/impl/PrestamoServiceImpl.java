package com.idat.service.impl;

import com.idat.dao.PrestamoDAO;
import com.idat.model.Prestamo;
import com.idat.service.PrestamoService;
import java.sql.SQLException;
import java.util.List;

public class PrestamoServiceImpl implements PrestamoService {
    
    private PrestamoDAO prestamoDAO = new PrestamoDAO();
    
    @Override
    public boolean realizarPrestamo(Prestamo prestamo) {
        try {
            return prestamoDAO.realizarPrestamo(prestamo);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean devolverPrestamo(Integer idPrestamo) {
        try {
            return prestamoDAO.devolverPrestamo(idPrestamo);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public List<Prestamo> listarPrestamosPorUsuario(Integer codigoUsuario) {
        try {
            return prestamoDAO.listarPorUsuario(codigoUsuario);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Prestamo> listarPrestamosActivos() {
        try {
            return prestamoDAO.listarActivos();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}

