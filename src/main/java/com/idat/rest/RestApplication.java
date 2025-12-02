package com.idat.rest;

import com.idat.security.AuthFilter;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;

import javax.ws.rs.ApplicationPath;

@ApplicationPath("/api")
public class RestApplication extends ResourceConfig {
    
    public RestApplication() {
        // Habilitar soporte JSON con Jackson primero
        register(JacksonFeature.class);
        
        // Registrar controladores REST
        register(AuthController.class);
        register(LibroController.class);
        register(UsuarioController.class);
        register(PrestamoController.class);
        
        // Registrar filtro de autenticación
        register(AuthFilter.class);
        
        // Escanear paquetes para encontrar recursos adicionales
        packages("com.idat.rest");
    }
}

