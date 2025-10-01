package com.colegio.model;

import java.time.LocalTime;

public class Horario {
    private Integer id;
    private Integer idMateria;
    private String diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String salon;

    public Horario() {}
    public Horario(Integer id, Integer idMateria, String diaSemana, LocalTime horaInicio, LocalTime horaFin, String salon) {
        this.id = id; this.idMateria = idMateria; this.diaSemana = diaSemana; this.horaInicio = horaInicio; this.horaFin = horaFin; this.salon = salon;
    }

    // getters/setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getIdMateria() { return idMateria; }
    public void setIdMateria(Integer idMateria) { this.idMateria = idMateria; }
    public String getDiaSemana() { return diaSemana; }
    public void setDiaSemana(String diaSemana) { this.diaSemana = diaSemana; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }
    public String getSalon() { return salon; }
    public void setSalon(String salon) { this.salon = salon; }

    @Override
    public String toString() {
        return "Horario{id="+id+", idMateria="+idMateria+", diaSemana='"+diaSemana+"', horaInicio="+horaInicio+", horaFin="+horaFin+", salon='"+salon+"'}";
    }
}
