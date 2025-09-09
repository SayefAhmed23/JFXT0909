module com.example.jfxt0909 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires eu.hansolo.tilesfx;

    opens com.example.jfxt0909 to javafx.fxml;
    exports com.example.jfxt0909;
}