package com.biblioteca.repository;

import com.biblioteca.model.Libro;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Libro.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    
    /**
     * Busca un libro por su ISBN.
     * 
     * @param isbn ISBN del libro
     * @return Libro encontrado o vacío
     */
    Optional<Libro> findByIsbn(String isbn);
    
    /**
     * Busca libros por título (búsqueda parcial, case-insensitive).
     * 
     * @param titulo Título o parte del título
     * @return Lista de libros encontrados
     */
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
    
    /**
     * Busca libros por autor (búsqueda parcial, case-insensitive).
     * 
     * @param autor Autor o parte del nombre del autor
     * @return Lista de libros encontrados
     */
    List<Libro> findByAutorContainingIgnoreCase(String autor);
    
    /**
     * Busca libros por categoría.
     * 
     * @param categoria Categoría del libro
     * @return Lista de libros encontrados
     */
    List<Libro> findByCategoria(String categoria);
    
    /**
     * Busca libros disponibles (con ejemplares disponibles > 0).
     * 
     * @return Lista de libros disponibles
     */
    @Query("SELECT l FROM Libro l WHERE l.ejemplaresDisponibles > 0")
    List<Libro> findLibrosDisponibles();
    
    /**
     * Busca libros por título o autor (búsqueda combinada).
     * 
     * @param termino Término de búsqueda
     * @return Lista de libros encontrados
     */
    @Query("SELECT l FROM Libro l WHERE " +
           "LOWER(l.titulo) LIKE LOWER(CONCAT('%', :termino, '%')) OR " +
           "LOWER(l.autor) LIKE LOWER(CONCAT('%', :termino, '%'))")
    List<Libro> buscarPorTituloOAutor(@Param("termino") String termino);
}

