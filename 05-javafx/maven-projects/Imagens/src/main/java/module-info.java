module com.example.imagens {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.imagens to javafx.fxml;
    exports com.example.imagens;
}