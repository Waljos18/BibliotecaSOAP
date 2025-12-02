package com.idat.soap;

import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;

public class BibliotecaSOAPClient {
    private static final String WSDL_URL = "http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca?wsdl";
    private static final String NAMESPACE = "http://soap.idat.com/";
    private static final String SERVICE_NAME = "BibliotecaWSService";
    
    private BibliotecaWS port;
    private boolean initialized = false;
    
    public BibliotecaSOAPClient() {
        initialize();
    }
    
    private void initialize() {
        try {
            URL url = new URL(WSDL_URL);
            QName qname = new QName(NAMESPACE, SERVICE_NAME);
            Service service = Service.create(url, qname);
            port = service.getPort(BibliotecaWS.class);
            initialized = true;
        } catch (Exception e) {
            System.err.println("Error inicializando cliente SOAP: " + e.getMessage());
            e.printStackTrace();
            initialized = false;
        }
    }
    
    private void ensureInitialized() {
        if (!initialized) {
            initialize();
        }
    }
    
    public String registrarUsuario(int codigo, String nombre, String apellido, 
                                   String email, String tipoUsuario, String password) {
        ensureInitialized();
        if (port == null) {
            return "Error: Cliente SOAP no disponible. Verifique que el servicio esté desplegado.";
        }
        try {
            return port.registrarUsuario(codigo, nombre, apellido, email, tipoUsuario, password);
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String buscarLibro(int codigo) {
        ensureInitialized();
        if (port == null) {
            return "Error: Cliente SOAP no disponible. Verifique que el servicio esté desplegado.";
        }
        try {
            return port.buscarLibro(codigo);
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String[] listarLibros() {
        ensureInitialized();
        if (port == null) {
            return new String[]{"Error: Cliente SOAP no disponible. Verifique que el servicio esté desplegado."};
        }
        try {
            return port.listarLibros();
        } catch (Exception e) {
            return new String[]{"Error: " + e.getMessage()};
        }
    }
    
    public String realizarPrestamo(int codigoUsuario, int codigoLibro) {
        ensureInitialized();
        if (port == null) {
            return "Error: Cliente SOAP no disponible. Verifique que el servicio esté desplegado.";
        }
        try {
            return port.realizarPrestamo(codigoUsuario, codigoLibro);
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}

