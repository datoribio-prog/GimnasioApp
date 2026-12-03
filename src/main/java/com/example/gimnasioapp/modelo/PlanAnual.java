package com.example.gimnasioapp.modelo;

public class PlanAnual extends Plan implements Descontable {

    public PlanAnual(int id, String nombre, double precioBase) {
        super(id, nombre, precioBase);
    }

    // Descuento del 15% sobre el monto recibido
    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.85;
    }

    // 12 meses de precio base, con el descuento aplicado
    @Override
    public double calcularPrecio() {
        return aplicarDescuento(getPrecioBase() * 12);
    }
}