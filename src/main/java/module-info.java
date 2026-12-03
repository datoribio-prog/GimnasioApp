module com.example.gimnasioapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens com.example.gimnasioapp to javafx.fxml;
    opens com.example.gimnasioapp.controlador to javafx.fxml;
    opens com.example.gimnasioapp.modelo to javafx.base;

    exports com.example.gimnasioapp;
    exports com.example.gimnasioapp.modelo;
    exports com.example.gimnasioapp.dao;
    exports com.example.gimnasioapp.controlador;
}