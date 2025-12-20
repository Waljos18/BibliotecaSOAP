package com.biblioteca.soap.impl;

import com.biblioteca.model.Libro;
import com.biblioteca.model.Prestamo;
import com.biblioteca.model.Usuario;
import com.biblioteca.service.LibroService;
import com.biblioteca.service.PrestamoService;
import com.biblioteca.service.UsuarioService;
import com.biblioteca.soap.BibliotecaSOAP;
import com.biblioteca.soap.dto.LibroDTO;
import com.biblioteca.soap.dto.PrestamoDTO;
import com.biblioteca.soap.dto.UsuarioDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.jws.WebService;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación del servicio SOAP BibliotecaSOAP.
 * 
 * <p>Esta implementación utiliza los servicios de negocio para
 * realizar las operaciones y convierte entre entidades JPA y DTOs.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@WebService(
    serviceName = "BibliotecaSOAPService",
    portName = "BibliotecaSOAPPort",
    targetNamespace = "http://biblioteca.com/soap",
    endpointInterface = "com.biblioteca.soap.BibliotecaSOAP"
)
@Service
public class BibliotecaSOAPImpl implements BibliotecaSOAP {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private LibroService libroService;

    @Autowired
    private PrestamoService prestamoService;

    @Override
    public UsuarioDTO registrarUsuario(UsuarioDTO usuarioDTO) throws Exception {
        try {
            Usuario usuario = convertirDTOAUsuario(usuarioDTO);
            Usuario usuarioRegistrado = usuarioService.registrarUsuario(usuario);
            return convertirUsuarioADTO(usuarioRegistrado);
        } catch (IllegalArgumentException e) {
            throw new Exception("Error al registrar usuario: " + e.getMessage(), e);
        }
    }

    @Override
    public List<LibroDTO> buscarLibro(String terminoBusqueda) throws Exception {
        try {
            List<Libro> libros = libroService.buscarLibro(terminoBusqueda);
            return libros.stream()
                .map(this::convertirLibroADTO)
                .collect(Collectors.toList());
        } catch (Exception e) {
            throw new Exception("Error al buscar libro: " + e.getMessage(), e);
        }
    }

    @Override
    public PrestamoDTO realizarPrestamo(Long idUsuario, Long idLibro, Integer diasPrestamo) throws Exception {
        try {
            Prestamo prestamo = prestamoService.realizarPrestamo(idUsuario, idLibro, diasPrestamo);
            return convertirPrestamoADTO(prestamo);
        } catch (IllegalArgumentException e) {
            throw new Exception("Error al realizar préstamo: " + e.getMessage(), e);
        }
    }

    /**
     * Convierte un UsuarioDTO a entidad Usuario.
     */
    private Usuario convertirDTOAUsuario(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNumeroIdentificacion(dto.getNumeroIdentificacion());
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setTelefono(dto.getTelefono());
        usuario.setUsername(dto.getUsername());
        usuario.setPassword("tempPassword123"); // Se debe proporcionar en el DTO o generar
        
        if (dto.getTipoUsuario() != null) {
            usuario.setTipoUsuario(Usuario.TipoUsuario.valueOf(dto.getTipoUsuario()));
        }
        
        return usuario;
    }

    /**
     * Convierte una entidad Usuario a UsuarioDTO.
     */
    private UsuarioDTO convertirUsuarioADTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setIdUsuario(usuario.getIdUsuario());
        dto.setNumeroIdentificacion(usuario.getNumeroIdentificacion());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());
        dto.setTelefono(usuario.getTelefono());
        dto.setTipoUsuario(usuario.getTipoUsuario() != null ? usuario.getTipoUsuario().name() : null);
        dto.setEstado(usuario.getEstado() != null ? usuario.getEstado().name() : null);
        dto.setFechaRegistro(usuario.getFechaRegistro());
        dto.setUsername(usuario.getUsername());
        return dto;
    }

    /**
     * Convierte una entidad Libro a LibroDTO.
     */
    private LibroDTO convertirLibroADTO(Libro libro) {
        LibroDTO dto = new LibroDTO();
        dto.setIdLibro(libro.getIdLibro());
        dto.setIsbn(libro.getIsbn());
        dto.setTitulo(libro.getTitulo());
        dto.setAutor(libro.getAutor());
        dto.setEditorial(libro.getEditorial());
        dto.setAnioPublicacion(libro.getAnioPublicacion());
        dto.setCategoria(libro.getCategoria());
        dto.setEjemplaresDisponibles(libro.getEjemplaresDisponibles());
        dto.setEjemplaresTotales(libro.getEjemplaresTotales());
        dto.setDescripcion(libro.getDescripcion());
        dto.setFechaRegistro(libro.getFechaRegistro());
        dto.setEstado(libro.getEstado() != null ? libro.getEstado().name() : null);
        return dto;
    }

    /**
     * Convierte una entidad Prestamo a PrestamoDTO.
     */
    private PrestamoDTO convertirPrestamoADTO(Prestamo prestamo) {
        PrestamoDTO dto = new PrestamoDTO();
        dto.setIdPrestamo(prestamo.getIdPrestamo());
        dto.setIdUsuario(prestamo.getUsuario().getIdUsuario());
        dto.setIdLibro(prestamo.getLibro().getIdLibro());
        dto.setNombreUsuario(prestamo.getUsuario().getNombre());
        dto.setTituloLibro(prestamo.getLibro().getTitulo());
        dto.setFechaPrestamo(prestamo.getFechaPrestamo());
        dto.setFechaDevolucionEsperada(prestamo.getFechaDevolucionEsperada());
        dto.setFechaDevolucionReal(prestamo.getFechaDevolucionReal());
        dto.setEstado(prestamo.getEstado() != null ? prestamo.getEstado().name() : null);
        dto.setObservaciones(prestamo.getObservaciones());
        dto.setMulta(prestamo.getMulta());
        return dto;
    }
}

