module com.example.hellofx002 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.hellofx002 to javafx.fxml;
    exports com.example.hellofx002;
}