package com.fca.biblioteca.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="persona")
public class Persona {
    @Id
    @Column(name = "idpersona")
    private int idPersona;
    @Column(name="nombre")
    private String nombre;
    @Column(name="primerapellido")
    private String primerApellido;
    @Column(name="segundoapellido")
    private String segundoApellido;
}
