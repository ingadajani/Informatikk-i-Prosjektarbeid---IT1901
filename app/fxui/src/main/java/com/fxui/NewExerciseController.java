package com.fxui;

import java.util.ArrayList;
import java.util.List;

import com.core.enums.Purpose;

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
        Exercise exercise = new Exercise(exerciseInfo.get(0), Purpose.valueOf(exerciseInfo.get(1)),Mechanics.valueOf(exerciseInfo.get(2)), Force.valueOf(exerciseInfo.get(3)));
        closeWindow();
    }
    //kalle på bruker, legge til exercise i exercise databasen og så lagre: directuser....autosave()
    //trykke på knappen = ny exerciseobjekt med informasjon fra fxml viewet
    //gjøre om til enum av den typen når man får streng og skal lage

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
