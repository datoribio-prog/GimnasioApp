package com.example.gimnasioapp.repositorio;

import com.example.gimnasioapp.dao.IPlanDAO;
import com.example.gimnasioapp.dao.ISocioDAO;
import com.example.gimnasioapp.dao.PlanDAO;
import com.example.gimnasioapp.dao.SocioDAO;
import com.example.gimnasioapp.modelo.Plan;
import com.example.gimnasioapp.modelo.Socio;

import java.sql.SQLException;
import java.util.List;

public class GimnasioRepository {

    // Trabaja con las interfaces, no con las clases concretas
    private final ISocioDAO socioDAO;
    private final IPlanDAO planDAO;

    public GimnasioRepository() {
        this.socioDAO = new SocioDAO();
        this.planDAO = new PlanDAO();
    }

    public void agregarSocio(Socio socio) throws SQLException {
        socioDAO.insertar(socio);
    }

    public List<Socio> obtenerSocios() throws SQLException {
        return socioDAO.listar();
    }

    public void actualizarSocio(Socio socio) throws SQLException {
        socioDAO.actualizar(socio);
    }

    public void eliminarSocio(int id) throws SQLException {
        socioDAO.eliminar(id);
    }

    public List<Plan> obtenerPlanes() throws SQLException {
        return planDAO.listar();
    }
}