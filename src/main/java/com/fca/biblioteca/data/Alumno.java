package com.fca.biblioteca.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "alumno")
public class Alumno {

    //Mediante las anotaciones, mapeamos los atributos a los valores de la tabla Alumno
    @Id
    @Column(name= "idalumno")
    private int idAlumno;
    @Column (name= "idpersona")
    private int idPersona;
    @Column (name= "numerocuenta")
    private String numeroCuenta;

    //Setters y getters
    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }
}//Fin de la clase
