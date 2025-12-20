package com.biblioteca.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

/**
 * Entidad que representa una reserva de libro.
 * 
 * <p>Una reserva permite a un usuario reservar un libro que
 * actualmente no está disponible.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Entity
@Table(name = "reservas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {

    /**
     * Identificador único de la reserva.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reserva")
    private Long idReserva;

    /**
     * Usuario que realiza la reserva.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    /**
     * Libro reservado.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_libro", nullable = false)
    private Libro libro;

    /**
     * Fecha en que se realiza la reserva.
     */
    @Column(name = "fecha_reserva", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaReserva = new Date();

    /**
     * Fecha límite para recoger el libro reservado.
     */
    @Column(name = "fecha_limite", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaLimite;

    /**
     * Estado de la reserva: PENDIENTE, CONFIRMADA, CANCELADA, VENCIDA.
     */
    @Column(name = "estado", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private EstadoReserva estado = EstadoReserva.PENDIENTE;

    /**
     * Enum para estados de la reserva.
     */
    public enum EstadoReserva {
        PENDIENTE,
        CONFIRMADA,
        CANCELADA,
        VENCIDA
    }
}

