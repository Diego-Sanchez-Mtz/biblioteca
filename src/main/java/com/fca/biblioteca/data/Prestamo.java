package com.fca.biblioteca.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name="prestamo")
public class Prestamo {
    @Id
    @Column(name="idprestamo")
    private int idPrestamo;
    @Column(name="idpersona")
    private int idPersona;
    @Column(name="idlibro")
    private int idLibro;
    @Column(name="fechaprestamo")
    private Date fechaPrestamo;
    @Column(name="diasprestamo")
    private int diasPrestamo;
}
