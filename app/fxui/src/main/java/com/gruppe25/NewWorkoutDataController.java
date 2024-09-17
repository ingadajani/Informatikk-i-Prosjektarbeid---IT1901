package com.gruppe25;

import java.io.IOException;

import javafx.fxml.FXML;

public class NewWorkoutDataController {
    

    /*
     * TODO
     * 
     * Må implementere kode s.a input data fra brukeren blir lagret og ny WorkoutSession objekt opprettes
     * Dette skal lagres automatisk i databasen til brukeren
     */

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
