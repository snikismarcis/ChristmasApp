module christmasapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens christmasapp to javafx.fxml;
    exports christmasapp;
}
