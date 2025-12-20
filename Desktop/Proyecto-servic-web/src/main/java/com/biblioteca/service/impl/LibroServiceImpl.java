package com.biblioteca.service.impl;

import com.biblioteca.model.Libro;
import com.biblioteca.repository.LibroRepository;
import com.biblioteca.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio para gestión de libros.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Service
@Transactional
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Override
    public Optional<Libro> buscarPorId(Long idLibro) {
        return libroRepository.findById(idLibro);
    }

    @Override
    public Optional<Libro> buscarPorIsbn(String isbn) {
        return libroRepository.findByIsbn(isbn);
    }

    @Override
    public List<Libro> buscarLibro(String termino) {
        if (termino == null || termino.trim().isEmpty()) {
            return libroRepository.findAll();
        }
        return libroRepository.buscarPorTituloOAutor(termino.trim());
    }

    @Override
    public List<Libro> obtenerLibrosDisponibles() {
        return libroRepository.findLibrosDisponibles();
    }

    @Override
    public List<Libro> obtenerTodosLosLibros() {
        return libroRepository.findAll();
    }

    @Override
    public Libro guardarLibro(Libro libro) {
        if (libro.getIsbn() == null || libro.getIsbn().trim().isEmpty()) {
            throw new IllegalArgumentException("El ISBN es obligatorio");
        }
        if (libro.getTitulo() == null || libro.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("El título es obligatorio");
        }
        if (libro.getAutor() == null || libro.getAutor().trim().isEmpty()) {
            throw new IllegalArgumentException("El autor es obligatorio");
        }
        
        // Si es un nuevo libro, inicializar ejemplares
        if (libro.getIdLibro() == null) {
            if (libro.getEjemplaresTotales() == null || libro.getEjemplaresTotales() < 0) {
                libro.setEjemplaresTotales(0);
            }
            if (libro.getEjemplaresDisponibles() == null) {
                libro.setEjemplaresDisponibles(libro.getEjemplaresTotales());
            }
        }
        
        return libroRepository.save(libro);
    }

    @Override
    public void eliminarLibro(Long idLibro) {
        libroRepository.deleteById(idLibro);
    }
}

