module gruppe25.app {
    requires javafx.controls;
    requires javafx.fxml;

    opens gruppe25.app to javafx.fxml;
    exports gruppe25.app;
}
