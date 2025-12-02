package com.idat.soap;

import com.idat.dao.LibroDAO;
import com.idat.dao.PrestamoDAO;
import com.idat.dao.UsuarioDAO;
import com.idat.model.Libro;
import com.idat.model.Prestamo;
import com.idat.model.Usuario;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@WebService(serviceName = "BibliotecaWS", targetNamespace = "http://soap.idat.com/")
public class BibliotecaWS {

    private LibroDAO libroDAO = new LibroDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private PrestamoDAO prestamoDAO = new PrestamoDAO();

    @WebMethod(operationName = "registrarUsuario")
    public String registrarUsuario(
            @WebParam(name = "codigo") int codigo,
            @WebParam(name = "nombre") String nombre,
            @WebParam(name = "apellido") String apellido,
            @WebParam(name = "email") String email,
            @WebParam(name = "tipoUsuario") String tipoUsuario,
            @WebParam(name = "password") String password) {
        
        try {
            // Verificar si el usuario ya existe
            if (usuarioDAO.existeUsuario(codigo)) {
                return "Error: El usuario con código " + codigo + " ya existe";
            }
            
            Usuario usuario = new Usuario();
            usuario.setCodigo(codigo);
            usuario.setNombre(nombre);
            usuario.setApellido(apellido);
            usuario.setEmail(email);
            usuario.setTipoUsuario(tipoUsuario);
            usuario.setEstado("ACTIVO");
            usuario.setPassword(password);
            
            if (usuarioDAO.registrarUsuario(usuario)) {
                return "Usuario registrado exitosamente\n" +
                       "Código: " + codigo + "\n" +
                       "Nombre: " + nombre + " " + apellido + "\n" +
                       "Email: " + email + "\n" +
                       "Tipo: " + tipoUsuario;
            } else {
                return "Error: No se pudo registrar el usuario";
            }
        } catch (SQLException e) {
            return "Error en la base de datos: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "buscarLibro")
    public String buscarLibro(@WebParam(name = "codigoLibro") int codigo) throws Exception {
        try {
            Libro libro = libroDAO.buscarPorCodigo(codigo);
            if (libro != null) {
                return "Código: " + libro.getCodigo() + 
                       " | Título: " + libro.getTitulo() + 
                       " | Autor: " + libro.getAutor() + 
                       " | Disponible: " + libro.getCantidadDisponible() + "/" + libro.getCantidadTotal();
            } else {
                throw new Exception("Libro no encontrado con código: " + codigo);
            }
        } catch (SQLException e) {
            throw new Exception("Error en la base de datos: " + e.getMessage());
        }
    }

    @WebMethod(operationName = "listarLibros")
    public String[] listarLibros() {
        try {
            List<Libro> libros = libroDAO.listarTodos();
            String[] resultado = new String[libros.size()];
            for (int i = 0; i < libros.size(); i++) {
                Libro libro = libros.get(i);
                resultado[i] = libro.getCodigo() + " - " + libro.getTitulo() + " (" + libro.getAutor() + ")";
            }
            return resultado;
        } catch (SQLException e) {
            return new String[]{"Error: " + e.getMessage()};
        }
    }

    @WebMethod(operationName = "realizarPrestamo")
    public String realizarPrestamo(
            @WebParam(name = "codigoUsuario") int codigoUsuario,
            @WebParam(name = "codigoLibro") int codigoLibro) {
        
        try {
            // Verificar que el usuario existe
            Usuario usuario = usuarioDAO.buscarPorCodigo(codigoUsuario);
            if (usuario == null) {
                return "Error: Usuario no encontrado con código: " + codigoUsuario;
            }
            
            // Verificar que el libro existe y está disponible
            Libro libro = libroDAO.buscarPorCodigo(codigoLibro);
            if (libro == null) {
                return "Error: Libro no encontrado con código: " + codigoLibro;
            }
            
            if (libro.getCantidadDisponible() <= 0) {
                return "Error: El libro no está disponible. Cantidad disponible: " + libro.getCantidadDisponible();
            }
            
            // Crear préstamo
            Prestamo prestamo = new Prestamo();
            prestamo.setCodigoUsuario(codigoUsuario);
            prestamo.setCodigoLibro(codigoLibro);
            prestamo.setFechaPrestamo(new Date());
            
            // Fecha de devolución esperada: 15 días desde hoy
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DAY_OF_MONTH, 15);
            prestamo.setFechaDevolucionEsperada(cal.getTime());
            prestamo.setEstado("ACTIVO");
            
            if (prestamoDAO.realizarPrestamo(prestamo)) {
                return "Préstamo registrado exitosamente\n" +
                       "Usuario: " + codigoUsuario + " - " + usuario.getNombreCompleto() + "\n" +
                       "Libro: " + codigoLibro + " - " + libro.getTitulo() + "\n" +
                       "Fecha de préstamo: " + new Date() + "\n" +
                       "Fecha de devolución esperada: " + cal.getTime();
            } else {
                return "Error: No se pudo realizar el préstamo";
            }
        } catch (SQLException e) {
            return "Error en la base de datos: " + e.getMessage();
        }
    }
}