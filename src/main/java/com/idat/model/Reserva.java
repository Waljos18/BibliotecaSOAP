package com.idat.model;

import java.io.Serializable;
import java.util.Date;

public class Reserva implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Integer id;
    private Integer codigoUsuario;
    private Integer codigoLibro;
    private Date fechaReserva;
    private Date fechaVencimiento;
    private String estado; // PENDIENTE, COMPLETADA, CANCELADA
    
    public Reserva() {
    }
    
    public Reserva(Integer id, Integer codigoUsuario, Integer codigoLibro, 
                   Date fechaReserva, Date fechaVencimiento) {
        this.id = id;
        this.codigoUsuario = codigoUsuario;
        this.codigoLibro = codigoLibro;
        this.fechaReserva = fechaReserva;
        this.fechaVencimiento = fechaVencimiento;
        this.estado = "PENDIENTE";
    }
    
    // Getters y Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public Integer getCodigoUsuario() {
        return codigoUsuario;
    }
    
    public void setCodigoUsuario(Integer codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }
    
    public Integer getCodigoLibro() {
        return codigoLibro;
    }
    
    public void setCodigoLibro(Integer codigoLibro) {
        this.codigoLibro = codigoLibro;
    }
    
    public Date getFechaReserva() {
        return fechaReserva;
    }
    
    public void setFechaReserva(Date fechaReserva) {
        this.fechaReserva = fechaReserva;
    }
    
    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }
    
    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
}

