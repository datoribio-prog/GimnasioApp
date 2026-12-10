package com.example.gimnasioapp.dao;

import com.example.gimnasioapp.modelo.Plan;

import java.sql.SQLException;
import java.util.List;

public interface IPlanDAO {
    List<Plan> listar() throws SQLException;

    Plan buscarPorId(int id) throws SQLException;
}