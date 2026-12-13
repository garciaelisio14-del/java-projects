module com.example.hellofx001 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.hellofx001 to javafx.fxml;
    exports com.example.hellofx001;
}