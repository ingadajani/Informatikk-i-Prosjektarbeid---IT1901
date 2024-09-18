package com.gruppe25;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainPageController {

    @FXML
    private Button newWorkoutButton;

    @FXML
    private Button repeatWorkoutButton;

    /*
     * TODO:
     * 
     * Hele denne FXML filen må implementeres ferdig,
     * ØVELSER, INNSTILLINGER og PROFIL
     * Disse må da også ha egne klasser og core-logikk samt lagringslogikk
     */

    @FXML
    void handleHelpClick() {

    }

    @FXML
    void handleNewWorkoutButton() {
        try {
            RepsAndRecordsUI.setRoot("newWorkoutData");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleRepeatWorkoutButton() {

    }
}
