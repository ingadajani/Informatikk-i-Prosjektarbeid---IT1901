package com.gruppe25;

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

    public Button getRemoveButton() {
        return removeButton;
    }

    public void setKilosLabel(String kilos) {
        kilosTextField.setText(kilos);
    }

    public void setRepsLabel(String reps) {
        repsTextField.setText(reps);
    }

    @FXML
    void handleRemoveButton() {

    }
}
