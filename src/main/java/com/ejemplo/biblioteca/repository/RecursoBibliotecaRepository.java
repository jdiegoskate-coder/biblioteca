package com.ejemplo.biblioteca.repository;

import com.ejemplo.biblioteca.model.RecursoBiblioteca;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecursoBibliotecaRepository extends JpaRepository<RecursoBiblioteca, Long> {

    List<RecursoBiblioteca> findByDisponibleTrue();
}
