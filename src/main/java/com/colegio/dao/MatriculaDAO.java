package com.colegio.dao;

import com.colegio.model.Matricula;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO {

    public int insert(Matricula m) throws Exception {
        String sql = "INSERT INTO matriculas (id_estudiante,id_materia,activo) VALUES (?,?,?)";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, m.getIdEstudiante());
            ps.setInt(2, m.getIdMateria());
            ps.setBoolean(3, m.getActivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public List<String> findMatriculasConEstudianteYMateria() throws Exception {
        List<String> salida = new ArrayList<>();
        String sql = "SELECT mt.id, e.nombre AS nombre_est, e.apellido AS apellido_est, m.nombre AS materia, mt.activo " +
                     "FROM matriculas mt " +
                     "INNER JOIN estudiantes e ON mt.id_estudiante = e.id " +
                     "INNER JOIN materias m ON mt.id_materia = m.id";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                salida.add("Matricula["+rs.getInt("id")+"] Estudiante: "+rs.getString("nombre_est")+" "+rs.getString("apellido_est")+
                           " - Materia: "+rs.getString("materia")+" - Activo: "+rs.getBoolean("activo"));
            }
        }
        return salida;
    }
}
