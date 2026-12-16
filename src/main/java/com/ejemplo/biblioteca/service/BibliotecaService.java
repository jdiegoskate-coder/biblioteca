package com.ejemplo.biblioteca.service;

import com.ejemplo.biblioteca.exception.RecursoNoEncontradoException;
import com.ejemplo.biblioteca.exception.ReglaNegocioException;
import com.ejemplo.biblioteca.model.Prestamo;
import com.ejemplo.biblioteca.model.RecursoBiblioteca;
import com.ejemplo.biblioteca.repository.PrestamoRepository;
import com.ejemplo.biblioteca.repository.RecursoBibliotecaRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BibliotecaService {

    private final RecursoBibliotecaRepository recursoRepository;
    private final PrestamoRepository prestamoRepository;

    public BibliotecaService(RecursoBibliotecaRepository recursoRepository, PrestamoRepository prestamoRepository) {
        this.recursoRepository = recursoRepository;
        this.prestamoRepository = prestamoRepository;
    }

    @Transactional
    public RecursoBiblioteca guardarRecurso(RecursoBiblioteca recurso) {
        return recursoRepository.save(recurso);
    }

    public List<RecursoBiblioteca> listarDisponibles() {
        return recursoRepository.findByDisponibleTrue();
    }

    @Transactional
    public Prestamo realizarPrestamo(Long recursoId, String nombreUsuario) {
        RecursoBiblioteca recurso = recursoRepository.findById(recursoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Recurso no encontrado con ID: " + recursoId));

        try {
            Prestamo nuevoPrestamo = new Prestamo(recurso, nombreUsuario);
            recursoRepository.save(recurso);
            return prestamoRepository.save(nuevoPrestamo);
        } catch (IllegalStateException ex) {
            throw new ReglaNegocioException(ex.getMessage());
        }
    }

    @Transactional
    public double devolverRecurso(Long prestamoId, LocalDate fechaDevolucion) {
        Prestamo prestamo = prestamoRepository.findById(prestamoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Prestamo no encontrado con ID: " + prestamoId));

        double multa = prestamo.registrarDevolucion(fechaDevolucion);
        recursoRepository.save(prestamo.getRecurso());
        prestamoRepository.save(prestamo);
        return multa;
    }
}
