package com.biblioteca.soap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import java.util.Date;

/**
 * DTO para transferencia de datos de Prestamo en servicios SOAP.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@XmlType(name = "PrestamoDTO")
@XmlAccessorType(XmlAccessType.FIELD)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrestamoDTO {

    @XmlElement(required = true)
    private Long idPrestamo;

    @XmlElement(required = true)
    private Long idUsuario;

    @XmlElement(required = true)
    private Long idLibro;

    private String nombreUsuario;
    private String tituloLibro;
    private Date fechaPrestamo;
    private Date fechaDevolucionEsperada;
    private Date fechaDevolucionReal;
    private String estado;
    private String observaciones;
    private Double multa;
}

