module com.example.javafxbd {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.javafxbd to javafx.fxml;
    exports com.example.javafxbd;
}