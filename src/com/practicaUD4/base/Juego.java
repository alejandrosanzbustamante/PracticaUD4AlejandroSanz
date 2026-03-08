package com.practicaUD4.base;

import org.bson.types.ObjectId;

/**
 * @author Clase Juego
 */
public class Juego {
    // Campos
    private ObjectId id;
    private String nombre;
    private String horaInicio;
    private int duracionMinutos;
    private String descripcion;
    private String idCompeticion;

    /**
     * Constructor Juego() vacío
     */
    public Juego() {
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

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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
     * @return nombre: horaInicio
     */
    @Override
    public String toString() {
        return nombre + ": " + horaInicio;
    }
}
