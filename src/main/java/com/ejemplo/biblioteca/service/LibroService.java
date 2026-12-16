package com.ejemplo.biblioteca.service;

import com.ejemplo.biblioteca.exception.RecursoNoEncontradoException;
import com.ejemplo.biblioteca.exception.ReglaNegocioException;
import com.ejemplo.biblioteca.model.Libro;
import com.ejemplo.biblioteca.repository.LibroRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    @Transactional
    public Libro registrar(Libro libro) {
        if (libroRepository.existsByIsbn(libro.getIsbn())) {
            throw new ReglaNegocioException("Ya existe un libro registrado con el ISBN: " + libro.getIsbn());
        }
        return libroRepository.save(libro);
    }

    public List<Libro> listarTodos() {
        return libroRepository.findAll();
    }

    public Libro buscarPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontro el libro con ID: " + id));
    }

    @Transactional
    public Libro actualizar(Long id, Libro datosActualizados) {
        Libro existente = buscarPorId(id);
        if (libroRepository.existsByIsbnAndIdNot(datosActualizados.getIsbn(), id)) {
            throw new ReglaNegocioException("Otro libro ya usa el ISBN: " + datosActualizados.getIsbn());
        }
        existente.setTitulo(datosActualizados.getTitulo());
        existente.setAutor(datosActualizados.getAutor());
        existente.setIsbn(datosActualizados.getIsbn());
        existente.setNumeroPaginas(datosActualizados.getNumeroPaginas());
        existente.setDisponible(datosActualizados.isDisponible());
        return libroRepository.save(existente);
    }

    @Transactional
    public void eliminar(Long id) {
        Libro existente = buscarPorId(id);
        if (!existente.isDisponible()) {
            throw new ReglaNegocioException("No se puede eliminar un libro que actualmente esta prestado");
        }
        libroRepository.delete(existente);
    }
}
