package com.example.gimnasioapp.modelo;

public class PlanMensual extends Plan {

    public PlanMensual(int id, String nombre, double precioBase) {
        super(id, nombre, precioBase);
    }

    // El plan mensual cobra el precio base completo
    @Override
    public double calcularPrecio() {
        return getPrecioBase();
    }
}