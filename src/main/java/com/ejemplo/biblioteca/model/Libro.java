package com.ejemplo.biblioteca.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Libro extends RecursoBiblioteca {

    @NotBlank(message = "El ISBN es obligatorio")
    @Pattern(regexp = "^[0-9-]{10,17}$", message = "El ISBN debe tener entre 10 y 17 caracteres validos")
    @Column(unique = true, nullable = false)
    private String isbn;

    @Min(value = 1, message = "El libro debe tener al menos 1 pagina")
    private int numeroPaginas;

    public Libro() {
    }

    public Libro(String titulo, String autor, String isbn, int numeroPaginas) {
        super(titulo, autor);
        this.isbn = isbn;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public int calcularDiasMaximosPrestamo() {
        return 15;
    }

    @Override
    public double calcularMultaPorDiaRetraso() {
        return 2000.0;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }
}
