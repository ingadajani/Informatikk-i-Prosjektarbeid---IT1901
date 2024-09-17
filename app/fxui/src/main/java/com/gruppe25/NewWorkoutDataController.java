package com.gruppe25;

import java.io.IOException;

import javafx.fxml.FXML;

public class NewWorkoutDataController {
    

    @FXML
    void handleFinishedButton() {
        try {
            RepsAndRecordsUI.setRoot("newWorkout");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleReturnButton() {
        try {
            RepsAndRecordsUI.setRoot("mainPage");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
