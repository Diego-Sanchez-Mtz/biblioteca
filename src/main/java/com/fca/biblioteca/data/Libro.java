package com.fca.biblioteca.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Year;

@Entity //Sirve para decirle a Spring que es una entidad
@Table(name= "libro")

public class Libro {
    @Id
    @Column(name= "idlibro")
    private int idLibro;
    @Column(name="titulo")
    private String titulo;
    @Column(name="aniopublicacion")
    private Year anioPublicacion;
    @Column(name="editorial")
    private String editorial;
    @Column(name="edicion")
    private String edicion;
    @Column(name="isbn")
    private String isbn;
    @Column(name="existencia")
    private int existencia;

    //Getters y setters

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setAnioPublicacion(Year anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public Year getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    public String getEdicion() {
        return edicion;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setExistencia(int existencia) {
        this.existencia = existencia;
    }

    public int getExistencia() {
        return existencia;
    }

}//Fin de la clase
