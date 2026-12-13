module com.example.welcome {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.welcome to javafx.fxml;
    exports com.example.welcome;
}