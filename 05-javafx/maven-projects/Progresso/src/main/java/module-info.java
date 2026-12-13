module com.example.progresso {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.progresso to javafx.fxml;
    exports com.example.progresso;
}