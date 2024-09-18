package com.gruppe25;

import java.io.IOException;

import javafx.fxml.FXML;

public class NewUserController {

    /*
     * TODO:
     * 
     * Må implementere logikk for å hente ut informasjon.
     * Må også implementere lagringslogikk
     */

    @FXML
    void handleReturnButton() {
        try {
            RepsAndRecordsUI.setRoot("login");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleCreateNewUser() {
        try {
            RepsAndRecordsUI.setRoot("mainPage");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
