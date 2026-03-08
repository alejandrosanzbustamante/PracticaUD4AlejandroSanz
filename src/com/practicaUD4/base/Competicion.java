package com.practicaUD4.base;

import org.bson.types.ObjectId;

/**
 * @author Clase Competicion
 */
public class Competicion {
    // Campos
    private ObjectId id;
    private String nombre;
    private String ubicacion;
    private String codigo;
    private String correo;
    private String telefono;
    private double premio;

    /**
     * Constructor Competicion() vacío
     */
    public Competicion() {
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

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public double getPremio() {
        return premio;
    }

    public void setPremio(double premio) {
        this.premio = premio;
    }

    /**
     * Método toString()
     *
     * @return nombre
     */
    @Override
    public String toString() {
        return nombre;
    }
}
