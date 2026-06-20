package com.esfeagape.modelo;

/**
 * Modelo que representa una Carrera técnica en ESFE ÁGAPE.
 */
public class Carrera {

    private int id;
    private String nombre;
    private String codigo;
    private String descripcion;
    private boolean estado;

    // Constructor vacío
    public Carrera() {
    }

    // Constructor con campos principales
    public Carrera(int id, String nombre, String codigo) {
        this.id = id;
        this.nombre = nombre;
        this.codigo = codigo;
        this.estado = true;
    }

    // Constructor completo
    public Carrera(int id, String nombre, String codigo, String descripcion, boolean estado) {
        this.id = id;
        this.nombre = nombre;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return nombre; // Útil para mostrar en JComboBox
    }
}
