package com.example.gimnasioapp.modelo;

public class PlanEstudiante extends Plan implements Descontable {

    public PlanEstudiante(int id, String nombre, double precioBase) {
        super(id, nombre, precioBase);
    }

    // Descuento fijo de $5.000, sin bajar de cero
    @Override
    public double aplicarDescuento(double monto) {
        return Math.max(monto - 5000, 0);
    }

    // Precio base del mes con el descuento aplicado
    @Override
    public double calcularPrecio() {
        return aplicarDescuento(getPrecioBase());
    }
}