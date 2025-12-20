package com.biblioteca.service.impl;

import com.biblioteca.model.Libro;
import com.biblioteca.model.Prestamo;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.LibroRepository;
import com.biblioteca.repository.PrestamoRepository;
import com.biblioteca.repository.UsuarioRepository;
import com.biblioteca.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio para gestión de préstamos.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Service
@Transactional
public class PrestamoServiceImpl implements PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private LibroRepository libroRepository;

    @Override
    public Prestamo realizarPrestamo(Long idUsuario, Long idLibro, Integer diasPrestamo) {
        // Validar usuario
        Usuario usuario = usuarioRepository.findById(idUsuario)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + idUsuario));

        if (usuario.getEstado() != Usuario.EstadoUsuario.ACTIVO) {
            throw new IllegalArgumentException("El usuario no está activo");
        }

        // Validar libro
        Libro libro = libroRepository.findById(idLibro)
            .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado con ID: " + idLibro));

        if (libro.getEjemplaresDisponibles() == null || libro.getEjemplaresDisponibles() <= 0) {
            throw new IllegalArgumentException("No hay ejemplares disponibles del libro: " + libro.getTitulo());
        }

        // Verificar préstamos vencidos del usuario
        List<Prestamo> prestamosVencidos = prestamoRepository.findPrestamosVencidos(new Date());
        boolean tienePrestamosVencidos = prestamosVencidos.stream()
            .anyMatch(p -> p.getUsuario().getIdUsuario().equals(idUsuario));
        
        if (tienePrestamosVencidos) {
            throw new IllegalArgumentException("El usuario tiene préstamos vencidos. Debe devolverlos antes de realizar nuevos préstamos.");
        }

        // Verificar límite de préstamos activos (ejemplo: máximo 5)
        Long prestamosActivos = prestamoRepository.countPrestamosActivosByUsuario(usuario);
        if (prestamosActivos >= 5) {
            throw new IllegalArgumentException("El usuario ha alcanzado el límite de préstamos activos (5)");
        }

        // Validar días de préstamo
        if (diasPrestamo == null || diasPrestamo <= 0) {
            diasPrestamo = 15; // Por defecto 15 días
        }

        // Crear préstamo
        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setLibro(libro);
        prestamo.setFechaPrestamo(new Date());
        
        // Calcular fecha de devolución esperada
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, diasPrestamo);
        prestamo.setFechaDevolucionEsperada(calendar.getTime());
        
        prestamo.setEstado(Prestamo.EstadoPrestamo.ACTIVO);

        // Reducir ejemplares disponibles
        libro.setEjemplaresDisponibles(libro.getEjemplaresDisponibles() - 1);
        libroRepository.save(libro);

        return prestamoRepository.save(prestamo);
    }

    @Override
    public Optional<Prestamo> buscarPorId(Long idPrestamo) {
        return prestamoRepository.findById(idPrestamo);
    }

    @Override
    public List<Prestamo> obtenerPrestamosPorUsuario(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + idUsuario));
        return prestamoRepository.findByUsuario(usuario);
    }

    @Override
    public List<Prestamo> obtenerPrestamosActivosPorUsuario(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
            .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + idUsuario));
        return prestamoRepository.findPrestamosActivosByUsuario(usuario);
    }

    @Override
    public Prestamo devolverLibro(Long idPrestamo) {
        Prestamo prestamo = prestamoRepository.findById(idPrestamo)
            .orElseThrow(() -> new IllegalArgumentException("Préstamo no encontrado con ID: " + idPrestamo));

        if (prestamo.getEstado() == Prestamo.EstadoPrestamo.DEVUELTO) {
            throw new IllegalArgumentException("El préstamo ya fue devuelto");
        }

        // Actualizar préstamo
        prestamo.setFechaDevolucionReal(new Date());
        prestamo.setEstado(Prestamo.EstadoPrestamo.DEVUELTO);

        // Verificar si está vencido y calcular multa
        if (prestamo.getFechaDevolucionReal().after(prestamo.getFechaDevolucionEsperada())) {
            long diasVencidos = (prestamo.getFechaDevolucionReal().getTime() - 
                               prestamo.getFechaDevolucionEsperada().getTime()) / (1000 * 60 * 60 * 24);
            prestamo.setMulta(diasVencidos * 1000.0); // Multa de 1000 por día
        }

        // Aumentar ejemplares disponibles
        Libro libro = prestamo.getLibro();
        libro.setEjemplaresDisponibles(libro.getEjemplaresDisponibles() + 1);
        libroRepository.save(libro);

        return prestamoRepository.save(prestamo);
    }

    @Override
    public List<Prestamo> obtenerTodosLosPrestamos() {
        return prestamoRepository.findAll();
    }

    @Override
    public List<Prestamo> obtenerPrestamosVencidos() {
        return prestamoRepository.findPrestamosVencidos(new Date());
    }
}

