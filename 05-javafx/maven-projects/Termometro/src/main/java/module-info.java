module com.example.termometro {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.termometro to javafx.fxml;
    exports com.example.termometro;
}