package com.example.gimnasioapp.controlador;

import com.example.gimnasioapp.modelo.DatoInvalidoException;
import com.example.gimnasioapp.modelo.Plan;
import com.example.gimnasioapp.modelo.Socio;
import com.example.gimnasioapp.repositorio.GimnasioRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.util.StringConverter;

import java.sql.SQLException;
import com.example.gimnasioapp.HelloApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class GimnasioController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtRut;
    @FXML private ComboBox<Plan> cmbPlan;
    @FXML private Label lblPrecio;
    @FXML private TableView<Socio> tablaSocios;
    @FXML private TableColumn<Socio, String> colNombre;
    @FXML private TableColumn<Socio, String> colRut;
    @FXML private TableColumn<Socio, String> colPlan;
    @FXML private TableColumn<Socio, String> colPrecio;

    // El controlador solo habla con el repositorio
    private final GimnasioRepository repositorio = new GimnasioRepository();

    @FXML
    public void initialize() {
        // Qué muestra cada columna de la tabla
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colRut.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRut()));
        colPlan.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPlan().getNombre()));
        colPrecio.setCellValueFactory(d -> new SimpleStringProperty(
                "$" + String.format("%.0f", d.getValue().getPlan().calcularPrecio())));

        // El combo muestra el nombre de cada plan
        cmbPlan.setConverter(new StringConverter<Plan>() {
            @Override
            public String toString(Plan plan) {
                return plan == null ? "" : plan.getNombre();
            }

            @Override
            public Plan fromString(String texto) {
                return null;
            }
        });

        try {
            cmbPlan.setItems(FXCollections.observableArrayList(repositorio.obtenerPlanes()));
        } catch (SQLException e) {
            mostrarError("No se pudieron cargar los planes: " + e.getMessage());
        }
        cargarSocios();

        // Al elegir un socio en la tabla, sus datos pasan al formulario
        tablaSocios.getSelectionModel().selectedItemProperty().addListener((obs, anterior, socio) -> {
            if (socio != null) {
                txtNombre.setText(socio.getNombre());
                txtRut.setText(socio.getRut());
                for (Plan p : cmbPlan.getItems()) {
                    if (p.getId() == socio.getPlan().getId()) {
                        cmbPlan.setValue(p);
                    }
                }
            }
        });

        // Al elegir un plan, se muestra su precio (polimorfismo)
        cmbPlan.valueProperty().addListener((obs, anterior, plan) -> {
            lblPrecio.setText(plan == null ? "" : "Precio: $" + String.format("%.0f", plan.calcularPrecio()));
        });
    }

    private void cargarSocios() {
        try {
            tablaSocios.setItems(FXCollections.observableArrayList(repositorio.obtenerSocios()));
        } catch (SQLException e) {
            mostrarError("No se pudieron cargar los socios: " + e.getMessage());
        }
    }

    @FXML
    private void agregarSocio() {
        try {
            Plan plan = cmbPlan.getValue();
            if (plan == null) {
                mostrarError("Debe elegir un plan");
                return;
            }
            Socio socio = new Socio(0, txtNombre.getText(), txtRut.getText(), plan);
            repositorio.agregarSocio(socio);
            cargarSocios();
            limpiar();
        } catch (DatoInvalidoException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error en la base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void actualizarSocio() {
        Socio seleccionado = tablaSocios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un socio de la tabla");
            return;
        }
        try {
            Plan plan = cmbPlan.getValue();
            if (plan == null) {
                mostrarError("Debe elegir un plan");
                return;
            }
            seleccionado.setNombre(txtNombre.getText());
            seleccionado.setRut(txtRut.getText());
            seleccionado.setPlan(plan);
            repositorio.actualizarSocio(seleccionado);
            cargarSocios();
            limpiar();
        } catch (DatoInvalidoException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error en la base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void eliminarSocio() {
        Socio seleccionado = tablaSocios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un socio de la tabla");
            return;
        }
        try {
            repositorio.eliminarSocio(seleccionado.getId());
            cargarSocios();
            limpiar();
        } catch (SQLException e) {
            mostrarError("Error en la base de datos: " + e.getMessage());
        }
    }
    @FXML
    private void verDetalle() {
        Socio seleccionado = tablaSocios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un socio de la tabla");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("detalle-view.fxml"));
            Parent raiz = loader.load();

            // Se pasa el socio al controlador de la ventana de detalle
            DetalleController detalle = loader.getController();
            detalle.setSocio(seleccionado);

            Stage ventana = new Stage();
            ventana.setTitle("Detalle del socio");
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.setScene(new Scene(raiz, 350, 250));
            ventana.show();
        } catch (IOException e) {
            mostrarError("No se pudo abrir el detalle: " + e.getMessage());
        }
    }
    @FXML
    private void limpiar() {
        txtNombre.clear();
        txtRut.clear();
        cmbPlan.setValue(null);
        tablaSocios.getSelectionModel().clearSelection();
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}