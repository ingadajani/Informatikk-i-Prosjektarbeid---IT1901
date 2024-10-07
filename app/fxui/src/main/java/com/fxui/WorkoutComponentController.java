package com.fxui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class WorkoutComponentController {
    

    @FXML
    private Label workoutNameLabel;

    @FXML
    private Label targetMuscleLabel;

    @FXML
    private Button removeButton;

    @FXML
    private Button infoButton;

    // TODO: implementere metoden

    @FXML
    private void handleInfoButtonClick() {
        
    }
    
    // METODER
    
    public Button getRemoveButton() {
        return removeButton;
    }

    public void setWorkoutNameLabel(String workout) {
        workoutNameLabel.setText(workout);
    }

    public void setTargetMuscleLabel(String muscle) {
        targetMuscleLabel.setText(muscle);
    }

    public void workoutListVersion() {
        removeButton.setVisible(false);
        infoButton.setTranslateX(infoButton.getTranslateX() + 50);
    }

}
