module com.example.trocarcor {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.trocarcor to javafx.fxml;
    exports com.example.trocarcor;
}