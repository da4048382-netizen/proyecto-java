package com.colegio.model;

import java.time.LocalDate;

public class Nota {
    private Integer id;
    private Integer idMatricula;
    private Double nota;
    private LocalDate fechaRegistro;

    public Nota() {}
    public Nota(Integer id, Integer idMatricula, Double nota, LocalDate fechaRegistro) {
        this.id = id; this.idMatricula = idMatricula; this.nota = nota; this.fechaRegistro = fechaRegistro;
    }
    public Nota(Integer idMatricula, Double nota, LocalDate fechaRegistro) { this(null, idMatricula, nota, fechaRegistro); }

    // getters/setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getIdMatricula() { return idMatricula; }
    public void setIdMatricula(Integer idMatricula) { this.idMatricula = idMatricula; }
    public Double getNota() { return nota; }
    public void setNota(Double nota) { this.nota = nota; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    @Override
    public String toString() {
        return "Nota{id="+id+", idMatricula="+idMatricula+", nota="+nota+", fechaRegistro="+fechaRegistro+"}";
    }
}
