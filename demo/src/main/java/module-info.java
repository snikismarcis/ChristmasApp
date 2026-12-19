module christmasapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.databind;

    opens christmasapp to javafx.fxml;
    opens christmasapp.model to com.fasterxml.jackson.databind;
    exports christmasapp;
    exports christmasapp.model;
}
