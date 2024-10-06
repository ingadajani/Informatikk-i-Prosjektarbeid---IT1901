module com.fxui {
    requires transitive javafx.controls;
    requires javafx.fxml;
    requires transitive com.core;
    requires com.rest;
    
    opens com.fxui to javafx.fxml, javafx.graphics, org.testfx, org.junit.jupiter.api;

    exports com.fxui;
    exports com.fxui.util;
}
