module com.example.gimnasioapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.gimnasioapp to javafx.fxml;
    exports com.example.gimnasioapp;
}