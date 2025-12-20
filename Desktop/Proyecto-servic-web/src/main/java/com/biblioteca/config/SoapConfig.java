package com.biblioteca.config;

import com.biblioteca.soap.BibliotecaSOAP;
import com.biblioteca.soap.impl.BibliotecaSOAPImpl;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.xml.ws.Endpoint;

/**
 * Configuración para el servicio SOAP con Apache CXF.
 * 
 * <p>Esta configuración expone el servicio BibliotecaSOAP como endpoint SOAP
 * que será accesible a través de WSDL.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Configuration
public class SoapConfig {

    @Autowired(required = false)
    private Bus bus;

    @Autowired
    private BibliotecaSOAPImpl bibliotecaSOAP;

    /**
     * Crea el endpoint SOAP para el servicio BibliotecaSOAP.
     * 
     * <p>El WSDL estará disponible en: http://localhost:8080/biblioteca/soap/BibliotecaSOAP?wsdl
     * 
     * @return Endpoint configurado
     */
    @Bean
    public Endpoint bibliotecaSOAPEndpoint() {
        if (bus == null) {
            // Si el bus no está disponible, crear uno nuevo
            org.apache.cxf.bus.spring.SpringBus springBus = new org.apache.cxf.bus.spring.SpringBus();
            EndpointImpl endpoint = new EndpointImpl(springBus, bibliotecaSOAP);
            endpoint.publish("/BibliotecaSOAP");
            return endpoint;
        }
        EndpointImpl endpoint = new EndpointImpl(bus, bibliotecaSOAP);
        endpoint.publish("/BibliotecaSOAP");
        return endpoint;
    }
}

