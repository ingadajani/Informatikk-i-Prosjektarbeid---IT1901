package com.fxui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label; 

public class ExerciseComponentController {
    

    @FXML
    private Label exerciseNameLabel;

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

    public void setExerciseNameLabel(String exercise) {
        exerciseNameLabel.setText(exercise);
    }

    public void setTargetMuscleLabel(String muscle) {
        targetMuscleLabel.setText(muscle);
    }

    public void exerciseListVersion() {
        removeButton.setVisible(false);
        infoButton.setTranslateX(infoButton.getTranslateX() + 50);
    }

}
