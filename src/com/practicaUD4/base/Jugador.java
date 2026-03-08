package com.practicaUD4.base;

import org.bson.types.ObjectId;

import java.time.LocalDate;

/**
 * @author Clase Jugador
 */
public class Jugador {
    // Campos
    private ObjectId id;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private String alias;
    private String telefono;
    private String correo;
    private String idCompeticion;

    /**
     * Constructor Jugador() vacío
     */
    public Jugador() {
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getIdCompeticion() {
        return idCompeticion;
    }

    public void setIdCompeticion(String idCompeticion) {
        this.idCompeticion = idCompeticion;
    }

    /**
     * Método toString()
     *
     * @return apellido, nombre
     */
    @Override
    public String toString() {
        return apellido + ", " + nombre;
    }
}
