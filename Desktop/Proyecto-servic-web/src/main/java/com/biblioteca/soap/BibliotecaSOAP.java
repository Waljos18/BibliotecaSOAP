package com.biblioteca.soap;

import com.biblioteca.soap.dto.LibroDTO;
import com.biblioteca.soap.dto.PrestamoDTO;
import com.biblioteca.soap.dto.UsuarioDTO;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import java.util.List;

/**
 * Interfaz del servicio SOAP para gestión de biblioteca.
 * 
 * <p>Este servicio expone operaciones para:
 * <ul>
 *   <li>Registrar usuarios</li>
 *   <li>Buscar libros</li>
 *   <li>Realizar préstamos</li>
 * </ul>
 * 
 * <p>El servicio utiliza WS-Security para autenticación.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@WebService(name = "BibliotecaSOAP", targetNamespace = "http://biblioteca.com/soap")
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL)
public interface BibliotecaSOAP {

    /**
     * Registra un nuevo usuario en el sistema.
     * 
     * @param usuarioDTO Datos del usuario a registrar
     * @return Usuario registrado con ID asignado
     * @throws Exception Si el usuario ya existe o los datos son inválidos
     */
    @WebMethod(operationName = "registrarUsuario")
    @WebResult(name = "usuarioRegistrado")
    UsuarioDTO registrarUsuario(
        @WebParam(name = "usuario") UsuarioDTO usuarioDTO
    ) throws Exception;

    /**
     * Busca libros por título, autor o ISBN.
     * 
     * @param terminoBusqueda Término de búsqueda (título, autor o ISBN)
     * @return Lista de libros encontrados
     * @throws Exception Si ocurre un error en la búsqueda
     */
    @WebMethod(operationName = "buscarLibro")
    @WebResult(name = "libros")
    List<LibroDTO> buscarLibro(
        @WebParam(name = "terminoBusqueda") String terminoBusqueda
    ) throws Exception;

    /**
     * Realiza un préstamo de libro a un usuario.
     * 
     * @param idUsuario Identificador del usuario
     * @param idLibro Identificador del libro
     * @param diasPrestamo Número de días del préstamo (opcional, por defecto 15)
     * @return Préstamo creado
     * @throws Exception Si el usuario o libro no existen, no hay ejemplares disponibles,
     *         o el usuario tiene préstamos vencidos
     */
    @WebMethod(operationName = "realizarPrestamo")
    @WebResult(name = "prestamo")
    PrestamoDTO realizarPrestamo(
        @WebParam(name = "idUsuario") Long idUsuario,
        @WebParam(name = "idLibro") Long idLibro,
        @WebParam(name = "diasPrestamo") Integer diasPrestamo
    ) throws Exception;
}

