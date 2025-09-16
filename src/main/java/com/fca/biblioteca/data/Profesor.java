package com.fca.biblioteca.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="profesor")
public class Profesor {
    @Id
    @Column(name="idprofesor")
    int idProfesor;
    @Column(name="idpersona")
    int idPersona;
    @Column(name="numerotrabajador")
    String numeroTrabajador;

}
