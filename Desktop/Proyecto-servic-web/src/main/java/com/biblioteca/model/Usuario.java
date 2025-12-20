package com.biblioteca.model;

import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

/**
 * Entidad que representa un usuario de la biblioteca.
 * 
 * <p>Un usuario puede ser estudiante, profesor o personal administrativo.
 * Los usuarios pueden realizar préstamos y reservas de libros.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    /**
     * Identificador único del usuario.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    /**
     * Número de identificación del usuario (cédula, DNI, etc.).
     */
    @Column(name = "numero_identificacion", unique = true, nullable = false, length = 50)
    private String numeroIdentificacion;

    /**
     * Nombre completo del usuario.
     */
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    /**
     * Correo electrónico del usuario.
     */
    @Column(name = "email", unique = true, nullable = false, length = 100)
    private String email;

    /**
     * Teléfono de contacto del usuario.
     */
    @Column(name = "telefono", length = 20)
    private String telefono;

    /**
     * Tipo de usuario: ESTUDIANTE, PROFESOR, ADMINISTRATIVO.
     */
    @Column(name = "tipo_usuario", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private TipoUsuario tipoUsuario;

    /**
     * Estado del usuario: ACTIVO, INACTIVO, SUSPENDIDO.
     */
    @Column(name = "estado", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private EstadoUsuario estado = EstadoUsuario.ACTIVO;

    /**
     * Fecha de registro del usuario en el sistema.
     */
    @Column(name = "fecha_registro", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro = new Date();

    /**
     * Nombre de usuario para autenticación.
     */
    @Column(name = "username", unique = true, nullable = false, length = 50)
    private String username;

    /**
     * Contraseña encriptada del usuario.
     */
    @Column(name = "password", nullable = false, length = 255)
    private String password;

    /**
     * Enum para tipos de usuario.
     */
    public enum TipoUsuario {
        ESTUDIANTE,
        PROFESOR,
        ADMINISTRATIVO
    }

    /**
     * Enum para estados del usuario.
     */
    public enum EstadoUsuario {
        ACTIVO,
        INACTIVO,
        SUSPENDIDO
    }
}

