package com.idat.security;

import javax.annotation.Priority;
import javax.ws.rs.Priorities;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.Provider;
import java.io.IOException;

@Provider
@Priority(Priorities.AUTHENTICATION)
public class AuthFilter implements ContainerRequestFilter {
    
    private static final String AUTHENTICATION_SCHEME = "Bearer";
    
    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        String path = requestContext.getUriInfo().getPath();
        
        // Rutas públicas que no requieren autenticación
        if (path.contains("auth/login") || path.contains("auth/register")) {
            return;
        }
        
        // Obtener el token del header Authorization
        String authorizationHeader = requestContext.getHeaderString(HttpHeaders.AUTHORIZATION);
        
        if (authorizationHeader == null || !authorizationHeader.startsWith(AUTHENTICATION_SCHEME + " ")) {
            requestContext.abortWith(
                Response.status(Response.Status.UNAUTHORIZED)
                    .entity("{\"error\":\"Token de autenticación requerido\"}")
                    .build()
            );
            return;
        }
        
        // Extraer el token
        String token = authorizationHeader.substring(AUTHENTICATION_SCHEME.length()).trim();
        
        // Validar el token
        if (!JwtUtil.validateToken(token)) {
            requestContext.abortWith(
                Response.status(Response.Status.UNAUTHORIZED)
                    .entity("{\"error\":\"Token inválido o expirado\"}")
                    .build()
            );
        }
    }
}

