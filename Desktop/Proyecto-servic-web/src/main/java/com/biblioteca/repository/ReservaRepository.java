package com.biblioteca.repository;

import com.biblioteca.model.Reserva;
import com.biblioteca.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad Reserva.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    
    /**
     * Busca todas las reservas de un usuario.
     * 
     * @param usuario Usuario
     * @return Lista de reservas del usuario
     */
    List<Reserva> findByUsuario(Usuario usuario);
}

