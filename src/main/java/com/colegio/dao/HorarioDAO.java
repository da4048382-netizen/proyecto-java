package com.colegio.dao;

import com.colegio.model.Horario;
import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class HorarioDAO {

    public int insert(Horario h) throws Exception {
        String sql = "INSERT INTO horarios (id_materia, dia_semana, hora_inicio, hora_fin, salon) VALUES (?,?,?,?,?)";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            if (h.getIdMateria() == null) ps.setNull(1, Types.INTEGER);
            else ps.setInt(1, h.getIdMateria());
            ps.setString(2, h.getDiaSemana());
            ps.setTime(3, Time.valueOf(h.getHoraInicio()));
            ps.setTime(4, Time.valueOf(h.getHoraFin()));
            ps.setString(5, h.getSalon());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public List<String> findAll() throws Exception {
        List<String> out = new ArrayList<>();
        String sql = "SELECT h.id, m.nombre AS materia, h.dia_semana, h.hora_inicio, h.hora_fin, h.salon FROM horarios h LEFT JOIN materias m ON m.id = h.id_materia";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                out.add("Horario[id="+rs.getInt("id")+"] "+rs.getString("materia")+" - "+rs.getString("dia_semana")+" "+rs.getTime("hora_inicio")+" to "+rs.getTime("hora_fin")+" salon:"+rs.getString("salon"));
            }
        }
        return out;
    }
}
