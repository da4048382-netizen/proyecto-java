package com.colegio.model;

public class Matricula {
    private Integer id;
    private Integer idEstudiante;
    private Integer idMateria;
    private Boolean activo;

    public Matricula() {}
    public Matricula(Integer id, Integer idEstudiante, Integer idMateria, Boolean activo) {
        this.id = id; this.idEstudiante = idEstudiante; this.idMateria = idMateria; this.activo = activo;
    }
    public Matricula(Integer idEstudiante, Integer idMateria, Boolean activo) { this(null, idEstudiante, idMateria, activo); }

    // getters/setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getIdEstudiante() { return idEstudiante; }
    public void setIdEstudiante(Integer idEstudiante) { this.idEstudiante = idEstudiante; }
    public Integer getIdMateria() { return idMateria; }
    public void setIdMateria(Integer idMateria) { this.idMateria = idMateria; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return "Matricula{id="+id+", idEstudiante="+idEstudiante+", idMateria="+idMateria+", activo="+activo+"}";
    }
}
