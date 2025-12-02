package com.idat.rest;

import com.idat.model.Libro;
import com.idat.service.LibroService;
import com.idat.service.impl.LibroServiceImpl;
import com.idat.soap.BibliotecaSOAPClient;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/libros")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LibroController {
    
    private LibroService libroService = new LibroServiceImpl();
    private BibliotecaSOAPClient soapClient = new BibliotecaSOAPClient();
    
    @GET
    @Path("/{codigo}")
    public Response buscarLibro(@PathParam("codigo") Integer codigo) {
        // Consumir servicio SOAP
        String resultadoSOAP = soapClient.buscarLibro(codigo);
        
        // También obtener desde la base de datos para respuesta JSON estructurada
        Libro libro = libroService.buscarLibro(codigo);
        
        if (libro != null) {
            return Response.ok(libro).build();
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", resultadoSOAP);
            return Response.status(Response.Status.NOT_FOUND).entity(error).build();
        }
    }
    
    @GET
    public Response listarLibros() {
        // Consumir servicio SOAP
        String[] librosSOAP = soapClient.listarLibros();
        
        // Obtener desde la base de datos para respuesta JSON estructurada
        List<Libro> libros = libroService.listarLibros();
        
        if (libros != null && !libros.isEmpty()) {
            return Response.ok(libros).build();
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("libros", librosSOAP);
            response.put("mensaje", "Datos obtenidos desde servicio SOAP");
            return Response.ok(response).build();
        }
    }
}

