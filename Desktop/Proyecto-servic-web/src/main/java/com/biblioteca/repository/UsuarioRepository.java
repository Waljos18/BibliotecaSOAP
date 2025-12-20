package com.biblioteca.repository;

import com.biblioteca.model.Usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad Usuario.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    /**
     * Busca un usuario por su número de identificación.
     * 
     * @param numeroIdentificacion Número de identificación del usuario
     * @return Usuario encontrado o vacío
     */
    Optional<Usuario> findByNumeroIdentificacion(String numeroIdentificacion);
    
    /**
     * Busca un usuario por su email.
     * 
     * @param email Email del usuario
     * @return Usuario encontrado o vacío
     */
    Optional<Usuario> findByEmail(String email);
    
    /**
     * Busca un usuario por su nombre de usuario.
     * 
     * @param username Nombre de usuario
     * @return Usuario encontrado o vacío
     */
    Optional<Usuario> findByUsername(String username);
    
    /**
     * Verifica si existe un usuario con el email dado.
     * 
     * @param email Email a verificar
     * @return true si existe, false en caso contrario
     */
    boolean existsByEmail(String email);
    
    /**
     * Verifica si existe un usuario con el username dado.
     * 
     * @param username Username a verificar
     * @return true si existe, false en caso contrario
     */
    boolean existsByUsername(String username);
}

