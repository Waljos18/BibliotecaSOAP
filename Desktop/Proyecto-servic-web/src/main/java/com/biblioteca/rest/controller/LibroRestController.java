package com.biblioteca.rest.controller;

import com.biblioteca.model.Libro;
import com.biblioteca.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para gestión de libros.
 * 
 * <p>Este controlador expone endpoints REST que internamente
 * pueden consumir servicios SOAP o acceder directamente a los servicios de negocio.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/libros")
@CrossOrigin(origins = "*")
public class LibroRestController {

    @Autowired
    private LibroService libroService;

    /**
     * Busca libros por término de búsqueda (título, autor o ISBN).
     * 
     * @param termino Término de búsqueda
     * @return Lista de libros encontrados
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Libro>> buscarLibro(@RequestParam(required = false) String termino) {
        try {
            List<Libro> libros = libroService.buscarLibro(termino != null ? termino : "");
            return ResponseEntity.ok(libros);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Obtiene un libro por su ID.
     * 
     * @param id Identificador del libro
     * @return Libro encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerLibroPorId(@PathVariable Long id) {
        Optional<Libro> libro = libroService.buscarPorId(id);
        return libro.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Obtiene un libro por su ISBN.
     * 
     * @param isbn ISBN del libro
     * @return Libro encontrado
     */
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<Libro> obtenerLibroPorIsbn(@PathVariable String isbn) {
        Optional<Libro> libro = libroService.buscarPorIsbn(isbn);
        return libro.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Obtiene todos los libros disponibles.
     * 
     * @return Lista de libros disponibles
     */
    @GetMapping("/disponibles")
    public ResponseEntity<List<Libro>> obtenerLibrosDisponibles() {
        List<Libro> libros = libroService.obtenerLibrosDisponibles();
        return ResponseEntity.ok(libros);
    }

    /**
     * Obtiene todos los libros.
     * 
     * @return Lista de todos los libros
     */
    @GetMapping
    public ResponseEntity<List<Libro>> obtenerTodosLosLibros() {
        List<Libro> libros = libroService.obtenerTodosLosLibros();
        return ResponseEntity.ok(libros);
    }

    /**
     * Crea un nuevo libro.
     * 
     * @param libro Datos del libro
     * @return Libro creado
     */
    @PostMapping
    public ResponseEntity<Libro> crearLibro(@RequestBody Libro libro) {
        try {
            Libro libroCreado = libroService.guardarLibro(libro);
            return ResponseEntity.status(HttpStatus.CREATED).body(libroCreado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Actualiza un libro existente.
     * 
     * @param id Identificador del libro
     * @param libro Datos actualizados del libro
     * @return Libro actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizarLibro(@PathVariable Long id, @RequestBody Libro libro) {
        libro.setIdLibro(id);
        try {
            Libro libroActualizado = libroService.guardarLibro(libro);
            return ResponseEntity.ok(libroActualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Elimina un libro.
     * 
     * @param id Identificador del libro
     * @return Respuesta sin contenido
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable Long id) {
        libroService.eliminarLibro(id);
        return ResponseEntity.noContent().build();
    }
}

