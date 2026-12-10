package com.example.gimnasioapp.dao;

import com.example.gimnasioapp.modelo.Plan;
import com.example.gimnasioapp.modelo.PlanAnual;
import com.example.gimnasioapp.modelo.PlanEstudiante;
import com.example.gimnasioapp.modelo.PlanMensual;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlanDAO implements IPlanDAO {

    // Crea la clase hija correcta según el tipo guardado en la base
    private Plan crearPlan(int id, String nombre, double precioBase, String tipo) {
        switch (tipo) {
            case "ANUAL":
                return new PlanAnual(id, nombre, precioBase);
            case "ESTUDIANTE":
                return new PlanEstudiante(id, nombre, precioBase);
            default:
                return new PlanMensual(id, nombre, precioBase);
        }
    }

    public List<Plan> listar() throws SQLException {
        List<Plan> planes = new ArrayList<>();
        String sql = "SELECT id, nombre, precio_base, tipo FROM plan";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                planes.add(crearPlan(rs.getInt("id"), rs.getString("nombre"),
                        rs.getDouble("precio_base"), rs.getString("tipo")));
            }
        }
        return planes;
    }

    public Plan buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, precio_base, tipo FROM plan WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return crearPlan(rs.getInt("id"), rs.getString("nombre"),
                            rs.getDouble("precio_base"), rs.getString("tipo"));
                }
            }
        }
        return null;
    }
}