package com.fxui;

import java.io.IOException;
import java.util.Optional;

import com.core.User;
import com.fxui.util.GetUser;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainPageController {

    @FXML
    private Button newWorkoutButton;

    @FXML
    private Button repeatWorkoutButton;

    private User user;

    @FXML
    void initialize() {
        this.user = GetUser.getUser();
    }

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
