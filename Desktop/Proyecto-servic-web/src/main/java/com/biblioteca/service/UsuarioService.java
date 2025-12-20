package com.biblioteca.service;

import com.biblioteca.model.Usuario;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz del servicio para gestión de usuarios.
 * 
 * <p>Define las operaciones disponibles para la gestión de usuarios
 * en el sistema de biblioteca.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
public interface UsuarioService {
    
    /**
     * Registra un nuevo usuario en el sistema.
     * 
     * @param usuario Usuario a registrar
     * @return Usuario registrado con ID asignado
     * @throws IllegalArgumentException Si el usuario ya existe o los datos son inválidos
     */
    Usuario registrarUsuario(Usuario usuario);
    
    /**
     * Busca un usuario por su ID.
     * 
     * @param idUsuario Identificador del usuario
     * @return Usuario encontrado o vacío
     */
    Optional<Usuario> buscarPorId(Long idUsuario);
    
    /**
     * Busca un usuario por su número de identificación.
     * 
     * @param numeroIdentificacion Número de identificación
     * @return Usuario encontrado o vacío
     */
    Optional<Usuario> buscarPorNumeroIdentificacion(String numeroIdentificacion);
    
    /**
     * Busca un usuario por su email.
     * 
     * @param email Email del usuario
     * @return Usuario encontrado o vacío
     */
    Optional<Usuario> buscarPorEmail(String email);
    
    /**
     * Busca un usuario por su nombre de usuario.
     * 
     * @param username Nombre de usuario
     * @return Usuario encontrado o vacío
     */
    Optional<Usuario> buscarPorUsername(String username);
    
    /**
     * Obtiene todos los usuarios.
     * 
     * @return Lista de todos los usuarios
     */
    List<Usuario> obtenerTodosLosUsuarios();
    
    /**
     * Actualiza la información de un usuario.
     * 
     * @param usuario Usuario con datos actualizados
     * @return Usuario actualizado
     */
    Usuario actualizarUsuario(Usuario usuario);
    
    /**
     * Elimina un usuario por su ID.
     * 
     * @param idUsuario Identificador del usuario
     */
    void eliminarUsuario(Long idUsuario);
}

