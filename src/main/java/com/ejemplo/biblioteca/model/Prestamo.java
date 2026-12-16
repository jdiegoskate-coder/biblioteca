package com.ejemplo.biblioteca.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private RecursoBiblioteca recurso;

    private String nombreUsuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionEsperada;
    private LocalDate fechaDevolucionReal;

    public Prestamo() {
    }

    public Prestamo(RecursoBiblioteca recurso, String nombreUsuario) {
        recurso.prestar();
        this.recurso = recurso;
        this.nombreUsuario = nombreUsuario;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucionEsperada = this.fechaPrestamo.plusDays(recurso.calcularDiasMaximosPrestamo());
    }

    public double registrarDevolucion(LocalDate fechaEntrega) {
        this.fechaDevolucionReal = fechaEntrega;
        this.recurso.devolver();

        if (fechaEntrega.isAfter(fechaDevolucionEsperada)) {
            long diasRetraso = ChronoUnit.DAYS.between(fechaDevolucionEsperada, fechaEntrega);
            return diasRetraso * recurso.calcularMultaPorDiaRetraso();
        }
        return 0.0;
    }

    public Long getId() {
        return id;
    }

    public RecursoBiblioteca getRecurso() {
        return recurso;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucionEsperada() {
        return fechaDevolucionEsperada;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }
}
