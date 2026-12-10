package com.example.gimnasioapp.dao;

import com.example.gimnasioapp.modelo.Socio;

import java.sql.SQLException;
import java.util.List;

public interface ISocioDAO {
    void insertar(Socio socio) throws SQLException;

    List<Socio> listar() throws SQLException;

    void actualizar(Socio socio) throws SQLException;

    void eliminar(int id) throws SQLException;
}