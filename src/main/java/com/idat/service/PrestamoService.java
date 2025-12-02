package com.idat.service;

import com.idat.model.Prestamo;
import java.util.List;

public interface PrestamoService {
    boolean realizarPrestamo(Prestamo prestamo);
    boolean devolverPrestamo(Integer idPrestamo);
    List<Prestamo> listarPrestamosPorUsuario(Integer codigoUsuario);
    List<Prestamo> listarPrestamosActivos();
}

