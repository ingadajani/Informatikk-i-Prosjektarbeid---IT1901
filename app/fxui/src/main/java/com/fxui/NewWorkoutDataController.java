package com.fxui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.core.User;
import com.core.WorkoutSession;
import com.core.enums.Intensity;
import com.core.enums.Type;
import com.fxui.util.GetUser;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

public class NewWorkoutDataController {
    

    @FXML
    private ToggleGroup group1;

    @FXML
    private ToggleGroup group2;

    @FXML
    private TextField newWorkoutName;

    private User user;

    @FXML
    void initialize() {
        this.user = GetUser.getUser();
    }

    /*
     * TODO
     * 
     * Må implementere kode s.a input data fra brukeren blir lagret og ny WorkoutSession objekt opprettes
     * Dette skal lagres automatisk i databasen til brukeren
     */

    
    @FXML
    void handleFinishedButton() {
    try {
        List<String> workoutMetaData = getWorkoutInformation();
        WorkoutSession newWorkoutSession = new WorkoutSession(workoutMetaData.get(0), 
                                                                Enum.valueOf(Type.class, workoutMetaData.get(1)), 
                                                                Enum.valueOf(Intensity.class, workoutMetaData.get(2)));
        user.addSession(newWorkoutSession);
        DirectUserManagerAccess.autoSaveUserManager();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("newWorkout.fxml"));
        Parent root = loader.load(); 

        NewWorkoutController newWorkoutController = loader.getController();
        newWorkoutController.setCurrentWorkoutSession(newWorkoutSession);
        
        Stage stage = new Stage();
        stage.setScene(new Scene(root)); 
        stage.setTitle("New Workout"); 
        stage.show(); 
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

    // Metode for å hente ut input data fra brukeren

    public List<String> getWorkoutInformation() {

        List<String> exerciseData = new ArrayList<>();

        ToggleButton buttonGroupOne = (ToggleButton) group1.getSelectedToggle();
        ToggleButton buttonGroupTwo = (ToggleButton) group2.getSelectedToggle();

        if (newWorkoutName != null && buttonGroupOne != null && buttonGroupTwo != null) {
            exerciseData.add(newWorkoutName.getText());
            exerciseData.add(buttonGroupOne.getText());
            exerciseData.add(buttonGroupTwo.getText());
        } else {
            System.out.println("No button is selected");
        }

        System.out.println(exerciseData);

        return exerciseData;
    }
}
