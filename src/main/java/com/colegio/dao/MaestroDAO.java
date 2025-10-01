package com.colegio.dao;

import com.colegio.model.Maestro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaestroDAO {

    public int insert(Maestro m) throws Exception {
        String sql = "INSERT INTO maestros (nombre, apellido, departamento) VALUES (?,?,?)";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getApellido());
            ps.setString(3, m.getDepartamento());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    public List<Maestro> findAll() throws Exception {
        List<Maestro> list = new ArrayList<>();
        String sql = "SELECT id,nombre,apellido,departamento FROM maestros";
        try (Connection c = ConnectionManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Maestro(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido"), rs.getString("departamento")));
            }
        }
        return list;
    }
}
