package com.fxui.util;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class DisplayErrorMessage {
    

    public static void showError(String errorMessage, String title, String header) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(errorMessage);
        alert.getDialogPane().setMinSize(200, 200);
        alert.getDialogPane().setMaxSize(250, 400);
        alert.showAndWait();
    }
}
