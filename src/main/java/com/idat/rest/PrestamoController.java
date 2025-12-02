package com.idat.rest;

import com.idat.model.Prestamo;
import com.idat.service.PrestamoService;
import com.idat.service.impl.PrestamoServiceImpl;
import com.idat.soap.BibliotecaSOAPClient;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PrestamoController {
    
    private PrestamoService prestamoService = new PrestamoServiceImpl();
    private BibliotecaSOAPClient soapClient = new BibliotecaSOAPClient();
    
    @POST
    public Response realizarPrestamo(Prestamo prestamo) {
        if (prestamo.getCodigoUsuario() == null || prestamo.getCodigoLibro() == null) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Código de usuario y código de libro son requeridos");
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }
        
        // Consumir servicio SOAP
        String resultadoSOAP = soapClient.realizarPrestamo(
            prestamo.getCodigoUsuario(),
            prestamo.getCodigoLibro()
        );
        
        // Configurar fechas
        if (prestamo.getFechaPrestamo() == null) {
            prestamo.setFechaPrestamo(new Date());
        }
        if (prestamo.getFechaDevolucionEsperada() == null) {
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DAY_OF_MONTH, 15);
            prestamo.setFechaDevolucionEsperada(cal.getTime());
        }
        if (prestamo.getEstado() == null) {
            prestamo.setEstado("ACTIVO");
        }
        
        if (prestamoService.realizarPrestamo(prestamo)) {
            return Response.status(Response.Status.CREATED).entity(prestamo).build();
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", resultadoSOAP);
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }
    }
    
    @PUT
    @Path("/{id}/devolver")
    public Response devolverPrestamo(@PathParam("id") Integer id) {
        if (prestamoService.devolverPrestamo(id)) {
            Map<String, String> response = new HashMap<>();
            response.put("mensaje", "Préstamo devuelto exitosamente");
            return Response.ok(response).build();
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "No se pudo devolver el préstamo");
            return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
        }
    }
    
    @GET
    @Path("/usuario/{codigoUsuario}")
    public Response listarPrestamosPorUsuario(@PathParam("codigoUsuario") Integer codigoUsuario) {
        List<Prestamo> prestamos = prestamoService.listarPrestamosPorUsuario(codigoUsuario);
        if (prestamos != null) {
            return Response.ok(prestamos).build();
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al listar préstamos");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
        }
    }
    
    @GET
    @Path("/activos")
    public Response listarPrestamosActivos() {
        List<Prestamo> prestamos = prestamoService.listarPrestamosActivos();
        if (prestamos != null) {
            return Response.ok(prestamos).build();
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al listar préstamos activos");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
        }
    }
}

