package com.fxui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class RepsAndKilosComponentController {
    
    @FXML
    private Button removeButton;

    @FXML
    private TextField kilosTextField;

    @FXML
    private TextField repsTextField;

    // TODO //
    
    @FXML
    void handleRemoveButton() {
        
    }

    // METODER

    public Button getRemoveButton() {
        return removeButton;
    }
    
    public void setKilosLabel(String kilos) {
        kilosTextField.setText(kilos);
    }
    
    public void setRepsLabel(String reps) {
        repsTextField.setText(reps);
    }

    public TextField getKilosTextField() {
        return kilosTextField;
    }

    public TextField getRepsTextField() {
        return repsTextField;
    }
}
