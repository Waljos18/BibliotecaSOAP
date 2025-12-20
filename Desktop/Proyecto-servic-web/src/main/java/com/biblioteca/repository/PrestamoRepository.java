package com.biblioteca.repository;

import com.biblioteca.model.Prestamo;
import com.biblioteca.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

/**
 * Repositorio para la entidad Prestamo.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    
    /**
     * Busca todos los préstamos de un usuario.
     * 
     * @param usuario Usuario
     * @return Lista de préstamos del usuario
     */
    List<Prestamo> findByUsuario(Usuario usuario);
    
    /**
     * Busca préstamos activos de un usuario.
     * 
     * @param usuario Usuario
     * @return Lista de préstamos activos
     */
    @Query("SELECT p FROM Prestamo p WHERE p.usuario = :usuario AND p.estado = 'ACTIVO'")
    List<Prestamo> findPrestamosActivosByUsuario(@Param("usuario") Usuario usuario);
    
    /**
     * Busca préstamos vencidos (fecha de devolución esperada pasada y aún no devueltos).
     * 
     * @param fechaActual Fecha actual
     * @return Lista de préstamos vencidos
     */
    @Query("SELECT p FROM Prestamo p WHERE p.fechaDevolucionEsperada < :fechaActual " +
           "AND p.estado = 'ACTIVO'")
    List<Prestamo> findPrestamosVencidos(@Param("fechaActual") Date fechaActual);
    
    /**
     * Cuenta los préstamos activos de un usuario.
     * 
     * @param usuario Usuario
     * @return Número de préstamos activos
     */
    @Query("SELECT COUNT(p) FROM Prestamo p WHERE p.usuario = :usuario AND p.estado = 'ACTIVO'")
    Long countPrestamosActivosByUsuario(@Param("usuario") Usuario usuario);
}

