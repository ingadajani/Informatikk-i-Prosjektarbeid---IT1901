package com.gruppe25;

import java.io.IOException;

import javafx.fxml.FXML;

public class LoginController {

    /*
     * TODO:
     * 
     * Implementere validering av input,
     * 
     * Skal ikke kunne logge inn uten at brukernavn og passord eksisterer i databasen,
     * og at det stemmer overens med det som er lagret.
     */
    

    @FXML
    void handleLoginButton() {
        try {
            RepsAndRecordsUI.setRoot("mainPage");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleNewUser() {
        try {
            RepsAndRecordsUI.setRoot("newUser");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
