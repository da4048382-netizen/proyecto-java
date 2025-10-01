package com.colegio.model;

import java.time.LocalDate;

public class Estudiante {
    private Integer id;
    private String nombre;
    private String apellido;
    private Boolean activo;
    private LocalDate fechaInscripcion;

    public Estudiante() {}

    public Estudiante(Integer id, String nombre, String apellido, Boolean activo, LocalDate fechaInscripcion) {
        this.id = id; this.nombre = nombre; this.apellido = apellido; this.activo = activo; this.fechaInscripcion = fechaInscripcion;
    }

    public Estudiante(String nombre, String apellido, Boolean activo, LocalDate fechaInscripcion) {
        this(null, nombre, apellido, activo, fechaInscripcion);
    }

    // getters & setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
    public LocalDate getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(LocalDate fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; }

    @Override
    public String toString() {
        return "Estudiante{id="+id+", nombre='"+nombre+"', apellido='"+apellido+"', activo="+activo+", fechaInscripcion="+fechaInscripcion+"}";
    }
}
