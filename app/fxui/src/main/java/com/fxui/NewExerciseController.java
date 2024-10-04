package com.fxui;

import java.util.ArrayList;
import java.util.List;

import com.core.User;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;
import com.core.enums.Force;

import com.core.Exercise;

import com.fxui.util.GetUser;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

public class NewExerciseController {

    @FXML
    private Label newExerciseLabel;

    @FXML
    private TextField newExerciseName;

    @FXML
    private ToggleGroup group1;

    @FXML
    private ToggleGroup group2;

    @FXML
    ToggleGroup group3;

    // FXML METHODS

    @FXML
    void handleCloseButton() {
        closeWindow();
    }

    @FXML
    void handleSaveButton() {
        List<String> exerciseInfo = getExerciseInformation();
        Purpose purpose = Enum.valueOf(Purpose.class, exerciseInfo.get(1).toUpperCase());
        Mechanics mechanic = Enum.valueOf(Mechanics.class, exerciseInfo.get(2).toUpperCase());
        Force force = Enum.valueOf(Force.class, exerciseInfo.get(3).toUpperCase());


        Exercise exercise = new Exercise(exerciseInfo.get(0), purpose, mechanic, force);
        User user = GetUser.getUser();
        user.addExercise(exercise);
        DirectUserManagerAccess.autoSaveUserManager();
        closeWindow();
    }

    // METHODS

    private void closeWindow() {
        Stage stage = (Stage) newExerciseLabel.getScene().getWindow();
        stage.close();
    }

    // Henter ut data fra fxml filen og bruker-input.

    public List<String> getExerciseInformation() {

        List<String> exerciseData = new ArrayList<>();

        ToggleButton buttonGroupOne = (ToggleButton) group1.getSelectedToggle();
        ToggleButton buttonGroupTwo = (ToggleButton) group2.getSelectedToggle();
        ToggleButton buttonGroupThree = (ToggleButton) group3.getSelectedToggle();

        if (newExerciseName != null && buttonGroupOne != null && buttonGroupTwo != null && buttonGroupThree != null) {
            exerciseData.add(newExerciseName.getText());
            exerciseData.add(buttonGroupOne.getText());
            exerciseData.add(buttonGroupTwo.getText());
            exerciseData.add(buttonGroupThree.getText());
        } else {
            System.out.println("No button is selected");
        }

        System.out.println(exerciseData);

        return exerciseData;
    }
}
