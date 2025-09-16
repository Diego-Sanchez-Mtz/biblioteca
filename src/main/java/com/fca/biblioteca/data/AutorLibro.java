package com.fca.biblioteca.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "autorlibro")
public class AutorLibro {
    @Id
    @Column(name= "idautorlibro")
    private int idAutorLibro;
    @Column(name= "idautor")
    private int idAutor;
    @Column(name= "idlibro")
    private int idLibro;

    //Setters y getters

    public void setIdAutorLibro(int idAutorLibro) {
        this.idAutorLibro = idAutorLibro;
    }

    public int getIdAutorLibro() {
        return idAutorLibro;
    }

    public void setIdAutor(int idAutor) {
        this.idAutor = idAutor;
    }

    public int getIdAutor() {
        return idAutor;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public int getIdLibro() {
        return idLibro;
    }
}
