package com.biblioteca.service;

import com.biblioteca.model.Prestamo;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz del servicio para gestión de préstamos.
 * 
 * <p>Define las operaciones disponibles para la gestión de préstamos
 * en el sistema de biblioteca.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
public interface PrestamoService {
    
    /**
     * Realiza un préstamo de libro a un usuario.
     * 
     * @param idUsuario Identificador del usuario
     * @param idLibro Identificador del libro
     * @param diasPrestamo Número de días del préstamo
     * @return Préstamo creado
     * @throws IllegalArgumentException Si el usuario o libro no existen,
     *         no hay ejemplares disponibles, o el usuario tiene préstamos vencidos
     */
    Prestamo realizarPrestamo(Long idUsuario, Long idLibro, Integer diasPrestamo);
    
    /**
     * Busca un préstamo por su ID.
     * 
     * @param idPrestamo Identificador del préstamo
     * @return Préstamo encontrado o vacío
     */
    Optional<Prestamo> buscarPorId(Long idPrestamo);
    
    /**
     * Obtiene todos los préstamos de un usuario.
     * 
     * @param idUsuario Identificador del usuario
     * @return Lista de préstamos del usuario
     */
    List<Prestamo> obtenerPrestamosPorUsuario(Long idUsuario);
    
    /**
     * Obtiene los préstamos activos de un usuario.
     * 
     * @param idUsuario Identificador del usuario
     * @return Lista de préstamos activos
     */
    List<Prestamo> obtenerPrestamosActivosPorUsuario(Long idUsuario);
    
    /**
     * Devuelve un libro prestado.
     * 
     * @param idPrestamo Identificador del préstamo
     * @return Préstamo actualizado
     * @throws IllegalArgumentException Si el préstamo no existe o ya fue devuelto
     */
    Prestamo devolverLibro(Long idPrestamo);
    
    /**
     * Obtiene todos los préstamos.
     * 
     * @return Lista de todos los préstamos
     */
    List<Prestamo> obtenerTodosLosPrestamos();
    
    /**
     * Obtiene los préstamos vencidos.
     * 
     * @return Lista de préstamos vencidos
     */
    List<Prestamo> obtenerPrestamosVencidos();
}

