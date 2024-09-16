package com.gruppe25;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class exerciseComponentController {
    

    @FXML
    private Label exerciseNameLabel;

    @FXML
    private Label targetMuscleLabel;

    @FXML
    private Button removeButton;

    public Button getRemoveButton() {
        return removeButton;
    }

    @FXML
    private void handleInfoButtonClick() {

    }


    public void setExerciseNameLabel(String exercise) {
        exerciseNameLabel.setText(exercise);
    }

    public void setTargetMuscleLabel(String muscle) {
        targetMuscleLabel.setText(muscle);
    }

}
