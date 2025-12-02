package com.idat.model;

import java.io.Serializable;
import java.util.Date;

public class Prestamo implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Integer id;
    private Integer codigoUsuario;
    private Integer codigoLibro;
    private Date fechaPrestamo;
    private Date fechaDevolucion;
    private Date fechaDevolucionEsperada;
    private String estado; // ACTIVO, DEVUELTO, VENCIDO
    private Integer multa;
    
    public Prestamo() {
    }
    
    public Prestamo(Integer id, Integer codigoUsuario, Integer codigoLibro, 
                    Date fechaPrestamo, Date fechaDevolucionEsperada) {
        this.id = id;
        this.codigoUsuario = codigoUsuario;
        this.codigoLibro = codigoLibro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
        this.estado = "ACTIVO";
        this.multa = 0;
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
    
    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }
    
    public void setFechaPrestamo(Date fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }
    
    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }
    
    public void setFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }
    
    public Date getFechaDevolucionEsperada() {
        return fechaDevolucionEsperada;
    }
    
    public void setFechaDevolucionEsperada(Date fechaDevolucionEsperada) {
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public Integer getMulta() {
        return multa;
    }
    
    public void setMulta(Integer multa) {
        this.multa = multa;
    }
}

