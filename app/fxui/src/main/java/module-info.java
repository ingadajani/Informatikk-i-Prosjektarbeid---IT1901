module com.fxui {
    requires transitive javafx.controls;
    requires javafx.fxml;
    requires transitive com.core;
    requires com.rest;

    opens com.fxui to javafx.fxml;
    exports com.fxui;
}
