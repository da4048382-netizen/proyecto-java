package com.colegio.dao;

import com.colegio.model.Estudiante;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    public int insert(Estudiante e) throws Exception {
        String sql = "INSERT INTO estudiantes (nombre, apellido, activo, fecha_inscripcion) VALUES (?,?,?,?)";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getApellido());
            ps.setBoolean(3, e.getActivo());
            ps.setDate(4, Date.valueOf(e.getFechaInscripcion()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public List<Estudiante> findAll() throws Exception {
        List<Estudiante> list = new ArrayList<>();
        String sql = "SELECT id,nombre,apellido,activo,fecha_inscripcion FROM estudiantes";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Estudiante e = new Estudiante(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getBoolean("activo"),
                    rs.getDate("fecha_inscripcion").toLocalDate()
                );
                list.add(e);
            }
        }
        return list;
    }

    // JOIN example: obtener materias de un estudiante (por matriculas -> materias)
    public List<String> getMateriasDeEstudiante(int idEstudiante) throws Exception {
        List<String> materias = new ArrayList<>();
        String sql = "SELECT m.id, m.nombre FROM materias m INNER JOIN matriculas mm ON m.id = mm.id_materia WHERE mm.id_estudiante = ? AND mm.activo = 1";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    materias.add(rs.getInt("id")+" - "+rs.getString("nombre"));
                }
            }
        }
        return materias;
    }
}
