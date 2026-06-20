package com.esfeagape.modelo;

import java.time.LocalDateTime;

/**
 * Modelo que representa un Estudiante en el sistema ESFE ÁGAPE.
 */
public class Estudiante {

    private int id;
    private String nombreCompleto;
    private String carnet;
    private String anioAcademico;
    private int idCarrera;
    private String nombreCarrera; // Campo auxiliar para mostrar en tablas
    private LocalDateTime fechaRegistro;

    // Constructor vacío
    public Estudiante() {
    }

    // Constructor con campos principales (sin ID ni fecha)
    public Estudiante(String nombreCompleto, String carnet, String anioAcademico, int idCarrera) {
        this.nombreCompleto = nombreCompleto;
        this.carnet = carnet;
        this.anioAcademico = anioAcademico;
        this.idCarrera = idCarrera;
    }

    // Constructor completo
    public Estudiante(int id, String nombreCompleto, String carnet, String anioAcademico,
                      int idCarrera, String nombreCarrera, LocalDateTime fechaRegistro) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.carnet = carnet;
        this.anioAcademico = anioAcademico;
        this.idCarrera = idCarrera;
        this.nombreCarrera = nombreCarrera;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getAnioAcademico() {
        return anioAcademico;
    }

    public void setAnioAcademico(String anioAcademico) {
        this.anioAcademico = anioAcademico;
    }

    public int getIdCarrera() {
        return idCarrera;
    }

    public void setIdCarrera(int idCarrera) {
        this.idCarrera = idCarrera;
    }

    public String getNombreCarrera() {
        return nombreCarrera;
    }

    public void setNombreCarrera(String nombreCarrera) {
        this.nombreCarrera = nombreCarrera;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "id=" + id +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", carnet='" + carnet + '\'' +
                ", anioAcademico='" + anioAcademico + '\'' +
                ", carrera='" + nombreCarrera + '\'' +
                '}';
    }
}
