module com.core {
    requires transitive com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;

    exports com.core;
    exports com.core.enums;
    exports com.json;
}
