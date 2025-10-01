package com.colegio.dao;

import com.colegio.model.Materia;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MateriaDAO {

    public int insert(Materia m) throws Exception {
        String sql = "INSERT INTO materias (nombre, id_maestro) VALUES (?,?)";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getNombre());
            if (m.getIdMaestro() == null) ps.setNull(2, Types.INTEGER);
            else ps.setInt(2, m.getIdMaestro());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public List<Materia> findAll() throws Exception {
        List<Materia> list = new ArrayList<>();
        String sql = "SELECT id,nombre,id_maestro FROM materias";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Materia m = new Materia(rs.getInt("id"), rs.getString("nombre"), rs.getInt("id_maestro"));
                list.add(m);
            }
        }
        return list;
    }

    // ejemplo JOIN: materias con su maestro
    public List<String> findMateriasConMaestro() throws Exception {
        List<String> out = new ArrayList<>();
        String sql = "SELECT m.id, m.nombre, CONCAT(ma.nombre,' ',ma.apellido) AS maestro FROM materias m LEFT JOIN maestros ma ON ma.id = m.id_maestro";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                out.add(rs.getInt("id")+" - "+rs.getString("nombre")+"  (Maestro: "+rs.getString("maestro")+")");
            }
        }
        return out;
    }
}
