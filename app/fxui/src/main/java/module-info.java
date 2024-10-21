module com.fxui {
    requires transitive javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires transitive com.core;
    requires com.rest;
    requires java.net.http;

    opens com.fxui to javafx.fxml, javafx.graphics, org.testfx, org.junit.jupiter.api;

    exports com.fxui;
}
