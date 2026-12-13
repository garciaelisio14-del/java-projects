module com.example.caixadeescolha {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.caixadeescolha to javafx.fxml;
    exports com.example.caixadeescolha;
}