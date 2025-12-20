package com.biblioteca.rest.controller;

import com.biblioteca.model.Prestamo;
import com.biblioteca.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para gestión de préstamos.
 * 
 * <p>Este controlador expone endpoints REST que internamente
 * pueden consumir servicios SOAP o acceder directamente a los servicios de negocio.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/prestamos")
@CrossOrigin(origins = "*")
public class PrestamoRestController {

    @Autowired
    private PrestamoService prestamoService;

    /**
     * Realiza un préstamo de libro a un usuario.
     * 
     * @param idUsuario Identificador del usuario
     * @param idLibro Identificador del libro
     * @param diasPrestamo Número de días del préstamo (opcional, por defecto 15)
     * @return Préstamo creado
     */
    @PostMapping("/realizar")
    public ResponseEntity<Prestamo> realizarPrestamo(
            @RequestParam Long idUsuario,
            @RequestParam Long idLibro,
            @RequestParam(required = false, defaultValue = "15") Integer diasPrestamo) {
        try {
            Prestamo prestamo = prestamoService.realizarPrestamo(idUsuario, idLibro, diasPrestamo);
            return ResponseEntity.status(HttpStatus.CREATED).body(prestamo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Obtiene un préstamo por su ID.
     * 
     * @param id Identificador del préstamo
     * @return Préstamo encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<Prestamo> obtenerPrestamoPorId(@PathVariable Long id) {
        Optional<Prestamo> prestamo = prestamoService.buscarPorId(id);
        return prestamo.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Obtiene todos los préstamos de un usuario.
     * 
     * @param idUsuario Identificador del usuario
     * @return Lista de préstamos del usuario
     */
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<Prestamo>> obtenerPrestamosPorUsuario(@PathVariable Long idUsuario) {
        try {
            List<Prestamo> prestamos = prestamoService.obtenerPrestamosPorUsuario(idUsuario);
            return ResponseEntity.ok(prestamos);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Obtiene los préstamos activos de un usuario.
     * 
     * @param idUsuario Identificador del usuario
     * @return Lista de préstamos activos
     */
    @GetMapping("/usuario/{idUsuario}/activos")
    public ResponseEntity<List<Prestamo>> obtenerPrestamosActivosPorUsuario(@PathVariable Long idUsuario) {
        try {
            List<Prestamo> prestamos = prestamoService.obtenerPrestamosActivosPorUsuario(idUsuario);
            return ResponseEntity.ok(prestamos);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Devuelve un libro prestado.
     * 
     * @param id Identificador del préstamo
     * @return Préstamo actualizado
     */
    @PutMapping("/{id}/devolver")
    public ResponseEntity<Prestamo> devolverLibro(@PathVariable Long id) {
        try {
            Prestamo prestamo = prestamoService.devolverLibro(id);
            return ResponseEntity.ok(prestamo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Obtiene todos los préstamos.
     * 
     * @return Lista de todos los préstamos
     */
    @GetMapping
    public ResponseEntity<List<Prestamo>> obtenerTodosLosPrestamos() {
        List<Prestamo> prestamos = prestamoService.obtenerTodosLosPrestamos();
        return ResponseEntity.ok(prestamos);
    }

    /**
     * Obtiene los préstamos vencidos.
     * 
     * @return Lista de préstamos vencidos
     */
    @GetMapping("/vencidos")
    public ResponseEntity<List<Prestamo>> obtenerPrestamosVencidos() {
        List<Prestamo> prestamos = prestamoService.obtenerPrestamosVencidos();
        return ResponseEntity.ok(prestamos);
    }
}

