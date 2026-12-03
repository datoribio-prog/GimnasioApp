package com.example.gimnasioapp.modelo;

public class Socio {
    private int id;
    private String nombre;
    private String rut;
    private Plan plan;

    public Socio(int id, String nombre, String rut, Plan plan) throws DatoInvalidoException {
        this.id = id;
        setNombre(nombre);
        setRut(rut);
        this.plan = plan;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getRut() { return rut; }
    public Plan getPlan() { return plan; }

    public void setId(int id) { this.id = id; }
    public void setPlan(Plan plan) { this.plan = plan; }

    // Rechaza un nombre vacío
    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoInvalidoException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    // Rechaza un RUT vacío
    public void setRut(String rut) throws DatoInvalidoException {
        if (rut == null || rut.trim().isEmpty()) {
            throw new DatoInvalidoException("El RUT no puede estar vacío");
        }
        this.rut = rut;
    }
}