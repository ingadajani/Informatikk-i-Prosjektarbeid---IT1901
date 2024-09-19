module com.fxui {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.core;
    requires com.rest;

    opens com.fxui to javafx.fxml;
    exports com.fxui;
}
