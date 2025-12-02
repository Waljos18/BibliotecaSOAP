package com.idat.service;

import com.idat.model.Libro;
import java.util.List;

public interface LibroService {
    Libro buscarLibro(Integer codigo);
    List<Libro> listarLibros();
    boolean actualizarDisponibilidad(Integer codigo, Integer cantidad);
}

