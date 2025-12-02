package com.idat.rest;

import com.idat.dto.AuthRequest;
import com.idat.dto.AuthResponse;
import com.idat.model.Usuario;
import com.idat.security.JwtUtil;
import com.idat.service.UsuarioService;
import com.idat.service.impl.UsuarioServiceImpl;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthController {
    
    private UsuarioService usuarioService = new UsuarioServiceImpl();
    
    @POST
    @Path("/login")
    public Response login(AuthRequest authRequest) {
        if (authRequest.getEmail() == null || authRequest.getPassword() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new AuthResponse("Email y contraseña son requeridos"))
                    .build();
        }
        
        if (usuarioService.validarCredenciales(authRequest.getEmail(), authRequest.getPassword())) {
            Usuario usuario = usuarioService.buscarPorEmail(authRequest.getEmail());
            String token = JwtUtil.generateToken(usuario.getEmail(), usuario.getTipoUsuario(), usuario.getCodigo());
            
            AuthResponse response = new AuthResponse(token, usuario.getEmail(), 
                                                     usuario.getTipoUsuario(), usuario.getCodigo());
            return Response.ok(response).build();
        } else {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(new AuthResponse("Credenciales inválidas"))
                    .build();
        }
    }
    
    @POST
    @Path("/register")
    public Response register(Usuario usuario) {
        if (usuario.getCodigo() == null || usuario.getNombre() == null || 
            usuario.getEmail() == null || usuario.getPassword() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Datos incompletos\"}")
                    .build();
        }
        
        if (usuario.getTipoUsuario() == null) {
            usuario.setTipoUsuario("ESTUDIANTE");
        }
        if (usuario.getEstado() == null) {
            usuario.setEstado("ACTIVO");
        }
        
        if (usuarioService.registrarUsuario(usuario)) {
            String token = JwtUtil.generateToken(usuario.getEmail(), usuario.getTipoUsuario(), usuario.getCodigo());
            AuthResponse response = new AuthResponse(token, usuario.getEmail(), 
                                                     usuario.getTipoUsuario(), usuario.getCodigo());
            return Response.status(Response.Status.CREATED).entity(response).build();
        } else {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"No se pudo registrar el usuario\"}")
                    .build();
        }
    }
}

