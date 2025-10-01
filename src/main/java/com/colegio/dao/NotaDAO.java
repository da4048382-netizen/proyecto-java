package com.colegio.dao;

import com.colegio.model.Nota;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class NotaDAO {

    public int insert(Nota n) throws Exception {
        String sql = "INSERT INTO notas (id_matricula, nota, fecha_registro) VALUES (?,?,?)";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, n.getIdMatricula());
            ps.setDouble(2, n.getNota());
            ps.setDate(3, Date.valueOf(n.getFechaRegistro()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    // INNER JOIN example: obtener notas de un estudiante por sus matriculas
    public List<String> getNotasPorEstudiante(int idEstudiante) throws Exception {
        List<String> out = new ArrayList<>();
        String sql = "SELECT no.id, no.nota, no.fecha_registro, m.nombre AS materia " +
                     "FROM notas no " +
                     "INNER JOIN matriculas mt ON no.id_matricula = mt.id " +
                     "INNER JOIN materias m ON mt.id_materia = m.id " +
                     "WHERE mt.id_estudiante = ?";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    out.add("Nota[id="+rs.getInt("id")+"] " + rs.getString("materia") + " -> " + rs.getDouble("nota") + " ("+rs.getDate("fecha_registro")+")");
                }
            }
        }
        return out;
    }
}
