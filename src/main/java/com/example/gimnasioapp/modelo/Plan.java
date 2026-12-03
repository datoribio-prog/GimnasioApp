package com.example.gimnasioapp.modelo;

public abstract class Plan {
    private int id;
    private String nombre;
    private double precioBase;

    public Plan(int id, String nombre, double precioBase) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }

    // Cada plan hijo lo define a su manera (polimorfismo)
    public abstract double calcularPrecio();

    // Sobrecarga: precio base por una cantidad de meses
    public double calcularPrecio(int meses) {
        return precioBase * meses;
    }
}