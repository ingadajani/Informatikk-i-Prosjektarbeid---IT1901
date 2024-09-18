module fxui {
    requires javafx.controls;
    requires javafx.fxml;
    requires core;

    opens com.fxui to javafx.fxml;
    exports com.fxui;
}
