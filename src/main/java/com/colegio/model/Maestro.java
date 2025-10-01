package com.colegio.model;

public class Maestro {
    private Integer id;
    private String nombre;
    private String apellido;
    private String departamento;

    public Maestro() {}
    public Maestro(Integer id, String nombre, String apellido, String departamento) {
        this.id = id; this.nombre = nombre; this.apellido = apellido; this.departamento = departamento;
    }

    // getters/setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    @Override
    public String toString() {
        return "Maestro{id="+id+", nombre='"+nombre+"', apellido='"+apellido+"', departamento='"+departamento+"'}";
    }
}
