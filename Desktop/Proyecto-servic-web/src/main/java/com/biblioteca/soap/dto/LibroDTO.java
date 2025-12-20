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
 * DTO para transferencia de datos de Libro en servicios SOAP.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@XmlType(name = "LibroDTO")
@XmlAccessorType(XmlAccessType.FIELD)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibroDTO {

    @XmlElement(required = true)
    private Long idLibro;

    @XmlElement(required = true)
    private String isbn;

    @XmlElement(required = true)
    private String titulo;

    @XmlElement(required = true)
    private String autor;

    private String editorial;
    private Integer anioPublicacion;
    private String categoria;
    private Integer ejemplaresDisponibles;
    private Integer ejemplaresTotales;
    private String descripcion;
    private Date fechaRegistro;
    private String estado;
}

