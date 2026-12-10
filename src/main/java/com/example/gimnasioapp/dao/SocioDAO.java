package com.example.gimnasioapp.dao;

import com.example.gimnasioapp.modelo.DatoInvalidoException;
import com.example.gimnasioapp.modelo.Plan;
import com.example.gimnasioapp.modelo.Socio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SocioDAO implements ISocioDAO {

    private final PlanDAO planDAO = new PlanDAO();

    // CREATE
    public void insertar(Socio socio) throws SQLException {
        String sql = "INSERT INTO socio (nombre, rut, id_plan) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, socio.getNombre());
            ps.setString(2, socio.getRut());
            ps.setInt(3, socio.getPlan().getId());
            ps.executeUpdate();
        }
    }

    // READ
    public List<Socio> listar() throws SQLException {
        List<Socio> socios = new ArrayList<>();
        String sql = "SELECT id, nombre, rut, id_plan FROM socio";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Plan plan = planDAO.buscarPorId(rs.getInt("id_plan"));
                try {
                    socios.add(new Socio(rs.getInt("id"), rs.getString("nombre"),
                            rs.getString("rut"), plan));
                } catch (DatoInvalidoException e) {
                    throw new SQLException("Dato inválido en la base: " + e.getMessage());
                }
            }
        }
        return socios;
    }

    // UPDATE
    public void actualizar(Socio socio) throws SQLException {
        String sql = "UPDATE socio SET nombre = ?, rut = ?, id_plan = ? WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, socio.getNombre());
            ps.setString(2, socio.getRut());
            ps.setInt(3, socio.getPlan().getId());
            ps.setInt(4, socio.getId());
            ps.executeUpdate();
        }
    }

    // DELETE
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM socio WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
