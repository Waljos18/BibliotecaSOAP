package com.biblioteca.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

/**
 * Entidad que representa un préstamo de libro.
 * 
 * <p>Un préstamo relaciona un usuario con un libro y registra
 * las fechas de préstamo, devolución esperada y devolución real.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Entity
@Table(name = "prestamos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Prestamo {

    /**
     * Identificador único del préstamo.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prestamo")
    private Long idPrestamo;

    /**
     * Usuario que realiza el préstamo.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    /**
     * Libro prestado.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_libro", nullable = false)
    private Libro libro;

    /**
     * Fecha en que se realiza el préstamo.
     */
    @Column(name = "fecha_prestamo", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaPrestamo = new Date();

    /**
     * Fecha límite para devolver el libro.
     */
    @Column(name = "fecha_devolucion_esperada", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaDevolucionEsperada;

    /**
     * Fecha real en que se devuelve el libro (null si aún no se ha devuelto).
     */
    @Column(name = "fecha_devolucion_real")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaDevolucionReal;

    /**
     * Estado del préstamo: ACTIVO, DEVUELTO, VENCIDO.
     */
    @Column(name = "estado", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private EstadoPrestamo estado = EstadoPrestamo.ACTIVO;

    /**
     * Observaciones o notas sobre el préstamo.
     */
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

    /**
     * Multa aplicada si el préstamo se devuelve tarde (en moneda local).
     */
    @Column(name = "multa")
    private Double multa = 0.0;

    /**
     * Enum para estados del préstamo.
     */
    public enum EstadoPrestamo {
        ACTIVO,
        DEVUELTO,
        VENCIDO
    }
}

