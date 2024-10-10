package com.fxui;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class CloseOverlayController {


    @FXML
    private Button closeButton;

    @FXML
    void handleCloseButton() {
        try {
            RepsAndRecordsUI.setRoot("mainPage");
            closeWindow();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*
     * TODO:
     * 
     * Implementere lukking og lagringslogikk
     */

    @FXML
    void handleCloseAndSaveButton() {

        try {
            DirectUserManagerAccess.getInstance().autoSaveUserManager();
            RepsAndRecordsUI.setRoot("mainPage");
            closeWindow();
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }

    private void closeWindow() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}
