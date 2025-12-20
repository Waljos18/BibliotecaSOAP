package com.biblioteca.service;

import com.biblioteca.model.Libro;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz del servicio para gestión de libros.
 * 
 * <p>Define las operaciones disponibles para la gestión de libros
 * en el sistema de biblioteca.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
public interface LibroService {
    
    /**
     * Busca un libro por su ID.
     * 
     * @param idLibro Identificador del libro
     * @return Libro encontrado o vacío
     */
    Optional<Libro> buscarPorId(Long idLibro);
    
    /**
     * Busca un libro por su ISBN.
     * 
     * @param isbn ISBN del libro
     * @return Libro encontrado o vacío
     */
    Optional<Libro> buscarPorIsbn(String isbn);
    
    /**
     * Busca libros por título, autor o ambos.
     * 
     * @param termino Término de búsqueda (título o autor)
     * @return Lista de libros encontrados
     */
    List<Libro> buscarLibro(String termino);
    
    /**
     * Obtiene todos los libros disponibles.
     * 
     * @return Lista de libros disponibles
     */
    List<Libro> obtenerLibrosDisponibles();
    
    /**
     * Obtiene todos los libros.
     * 
     * @return Lista de todos los libros
     */
    List<Libro> obtenerTodosLosLibros();
    
    /**
     * Guarda o actualiza un libro.
     * 
     * @param libro Libro a guardar
     * @return Libro guardado
     */
    Libro guardarLibro(Libro libro);
    
    /**
     * Elimina un libro por su ID.
     * 
     * @param idLibro Identificador del libro
     */
    void eliminarLibro(Long idLibro);
}

