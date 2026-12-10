package com.example.gimnasioapp.controlador;

import com.example.gimnasioapp.modelo.Descontable;
import com.example.gimnasioapp.modelo.Plan;
import com.example.gimnasioapp.modelo.Socio;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DetalleController {

    @FXML private Label lblNombre;
    @FXML private Label lblRut;
    @FXML private Label lblPlan;
    @FXML private Label lblPrecio;
    @FXML private Label lblDescuento;

    // Recibe el socio desde la pantalla principal y muestra sus datos
    public void setSocio(Socio socio) {
        Plan plan = socio.getPlan();
        lblNombre.setText("Nombre: " + socio.getNombre());
        lblRut.setText("RUT: " + socio.getRut());
        lblPlan.setText("Plan: " + plan.getNombre());
        lblPrecio.setText("Precio: $" + String.format("%.0f", plan.calcularPrecio()));

        // Solo los planes con descuento implementan la interfaz Descontable
        if (plan instanceof Descontable) {
            lblDescuento.setText("Este plan tiene descuento");
        } else {
            lblDescuento.setText("Este plan no tiene descuento");
        }
    }

    @FXML
    private void cerrar() {
        Stage ventana = (Stage) lblNombre.getScene().getWindow();
        ventana.close();
    }
}