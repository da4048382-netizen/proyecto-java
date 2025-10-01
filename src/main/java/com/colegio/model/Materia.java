package com.colegio.model;

public class Materia {
    private Integer id;
    private String nombre;
    private Integer idMaestro;

    public Materia() {}
    public Materia(Integer id, String nombre, Integer idMaestro) {
        this.id = id; this.nombre = nombre; this.idMaestro = idMaestro;
    }
    public Materia(String nombre, Integer idMaestro) { this(null, nombre, idMaestro); }

    // getters/setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Integer getIdMaestro() { return idMaestro; }
    public void setIdMaestro(Integer idMaestro) { this.idMaestro = idMaestro; }

    @Override
    public String toString() {
        return "Materia{id="+id+", nombre='"+nombre+"', idMaestro="+idMaestro+"}";
    }
}
