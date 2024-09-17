package com.gruppe25;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainPageController {

    @FXML
    private Button newWorkoutButton;

    @FXML
    private Button repeatWorkoutButton;
    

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
