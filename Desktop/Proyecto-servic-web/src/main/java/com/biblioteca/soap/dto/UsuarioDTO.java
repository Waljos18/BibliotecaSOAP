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
 * DTO para transferencia de datos de Usuario en servicios SOAP.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@XmlType(name = "UsuarioDTO")
@XmlAccessorType(XmlAccessType.FIELD)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {

    @XmlElement(required = true)
    private Long idUsuario;

    @XmlElement(required = true)
    private String numeroIdentificacion;

    @XmlElement(required = true)
    private String nombre;

    @XmlElement(required = true)
    private String email;

    private String telefono;
    private String tipoUsuario;
    private String estado;
    private Date fechaRegistro;
    private String username;
}

