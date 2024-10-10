package com.fxui;

import java.io.IOException;
import java.time.LocalTime;

import com.core.User;
import com.core.WorkoutSession;
import com.fxui.util.GetUser;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class CloseOverlayController {


    @FXML
    private Button closeButton;

    private LocalTime duration;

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
            User user = GetUser.getUser();

            WorkoutSession currentSession = DirectUserManagerAccess.getInstance().getCurrentWorkoutSession();

            currentSession.setDurationTime(duration);

            user.addSession(currentSession);

            DirectUserManagerAccess.getInstance().autoSaveUserManager();
            RepsAndRecordsUI.setRoot("mainPage");
            closeWindow();
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }

    public void setSessionDurationTime(LocalTime duration) {
        this.duration = duration;
    }

    private void closeWindow() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}
