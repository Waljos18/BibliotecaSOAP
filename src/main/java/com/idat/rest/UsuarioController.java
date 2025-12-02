package com.idat.rest;

import com.idat.model.Usuario;
import com.idat.service.UsuarioService;
import com.idat.service.impl.UsuarioServiceImpl;
import com.idat.soap.BibliotecaSOAPClient;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioController {
    
    private UsuarioService usuarioService = new UsuarioServiceImpl();
    private BibliotecaSOAPClient soapClient = new BibliotecaSOAPClient();
    
    @POST
    public Response registrarUsuario(Usuario usuario) {
        if (usuario.getCodigo() == null || usuario.getNombre() == null || 
            usuario.getEmail() == null || usuario.getPassword() == null) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Datos incompletos");
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }
        
        // Consumir servicio SOAP
        String resultadoSOAP = soapClient.registrarUsuario(
            usuario.getCodigo(),
            usuario.getNombre(),
            usuario.getApellido() != null ? usuario.getApellido() : "",
            usuario.getEmail(),
            usuario.getTipoUsuario() != null ? usuario.getTipoUsuario() : "ESTUDIANTE",
            usuario.getPassword()
        );
        
        // Registrar también en la base de datos
        if (usuario.getTipoUsuario() == null) {
            usuario.setTipoUsuario("ESTUDIANTE");
        }
        if (usuario.getEstado() == null) {
            usuario.setEstado("ACTIVO");
        }
        
        if (usuarioService.registrarUsuario(usuario)) {
            // Ocultar password en la respuesta
            usuario.setPassword(null);
            return Response.status(Response.Status.CREATED).entity(usuario).build();
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", resultadoSOAP);
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }
    }
    
    @GET
    @Path("/{codigo}")
    public Response buscarUsuario(@PathParam("codigo") Integer codigo) {
        Usuario usuario = usuarioService.buscarUsuario(codigo);
        if (usuario != null) {
            usuario.setPassword(null); // No exponer password
            return Response.ok(usuario).build();
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Usuario no encontrado");
            return Response.status(Response.Status.NOT_FOUND).entity(error).build();
        }
    }
    
    @GET
    public Response listarUsuarios() {
        List<Usuario> usuarios = usuarioService.listarUsuarios();
        if (usuarios != null) {
            // Ocultar passwords
            usuarios.forEach(u -> u.setPassword(null));
            return Response.ok(usuarios).build();
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al listar usuarios");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
        }
    }
}

