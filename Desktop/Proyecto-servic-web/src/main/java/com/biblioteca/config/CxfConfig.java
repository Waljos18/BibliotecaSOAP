package com.biblioteca.config;

import com.fasterxml.jackson.jaxrs.json.JacksonJsonProvider;
import org.apache.cxf.bus.spring.SpringBus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de Apache CXF para servicios REST.
 * 
 * <p>Esta configuración establece CXF como proveedor JAX-RS
 * y configura el soporte para JSON.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Configuration
public class CxfConfig {

    /**
     * Configura el bus de Spring para CXF.
     * 
     * @return SpringBus configurado
     */
    @Bean(name = "cxf")
    public SpringBus springBus() {
        return new SpringBus();
    }

    /**
     * Configura el proveedor JSON para JAX-RS.
     * 
     * @return JacksonJsonProvider configurado
     */
    @Bean
    public JacksonJsonProvider jsonProvider() {
        return new JacksonJsonProvider();
    }
}

