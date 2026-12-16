package com.ejemplo.biblioteca.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.Min;

@Entity
public class Revista extends RecursoBiblioteca {

    @Min(value = 1, message = "El numero de edicion debe ser mayor que 0")
    private int numeroEdicion;

    public Revista() {
    }

    public Revista(String titulo, String autor, int numeroEdicion) {
        super(titulo, autor);
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public int calcularDiasMaximosPrestamo() {
        return 3;
    }

    @Override
    public double calcularMultaPorDiaRetraso() {
        return 1000.0;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }
}
