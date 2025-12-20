package com.biblioteca.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

/**
 * Entidad que representa un libro en la biblioteca.
 * 
 * <p>Un libro puede tener múltiples ejemplares y puede ser prestado
 * o reservado por los usuarios.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Entity
@Table(name = "libros")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Libro {

    /**
     * Identificador único del libro.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_libro")
    private Long idLibro;

    /**
     * ISBN del libro (International Standard Book Number).
     */
    @Column(name = "isbn", unique = true, nullable = false, length = 20)
    private String isbn;

    /**
     * Título del libro.
     */
    @Column(name = "titulo", nullable = false, length = 200)
    private String titulo;

    /**
     * Autor o autores del libro.
     */
    @Column(name = "autor", nullable = false, length = 200)
    private String autor;

    /**
     * Editorial del libro.
     */
    @Column(name = "editorial", length = 100)
    private String editorial;

    /**
     * Año de publicación.
     */
    @Column(name = "anio_publicacion")
    private Integer anioPublicacion;

    /**
     * Categoría o género del libro.
     */
    @Column(name = "categoria", length = 50)
    private String categoria;

    /**
     * Número total de ejemplares disponibles.
     */
    @Column(name = "ejemplares_disponibles", nullable = false)
    private Integer ejemplaresDisponibles = 0;

    /**
     * Número total de ejemplares en la biblioteca.
     */
    @Column(name = "ejemplares_totales", nullable = false)
    private Integer ejemplaresTotales = 0;

    /**
     * Descripción o resumen del libro.
     */
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    /**
     * Fecha de registro del libro en el sistema.
     */
    @Column(name = "fecha_registro", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro = new Date();

    /**
     * Estado del libro: DISPONIBLE, PRESTADO, RESERVADO, MANTENIMIENTO.
     */
    @Column(name = "estado", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private EstadoLibro estado = EstadoLibro.DISPONIBLE;

    /**
     * Enum para estados del libro.
     */
    public enum EstadoLibro {
        DISPONIBLE,
        PRESTADO,
        RESERVADO,
        MANTENIMIENTO
    }
}

