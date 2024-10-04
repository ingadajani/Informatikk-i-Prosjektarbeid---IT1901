package com.fxui;

import java.io.IOException;

import com.core.Exercise;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;

public class ExerciseListCell extends ListCell<Exercise> {

    // TODO: Denne klassen kan flyttes over til fxutility mappe
    
    private HBox root;
    private ExerciseComponentController controller;
    private boolean hideRemoveButton;


    public ExerciseListCell(boolean hideRemoveButton) {
        this.hideRemoveButton = hideRemoveButton;
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("exerciseListComponent.fxml"));
            root = loader.load();
            controller = loader.getController();

            if (hideRemoveButton) {
                controller.exerciseListVersion();
            }

            controller.getRemoveButton().setOnAction(e -> {
                getListView().getItems().remove(getItem());
            });

            root.prefWidthProperty().bind(getListView().widthProperty().subtract(2));
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void updateItem(Exercise exercise, boolean empty) {
        super.updateItem(exercise, empty);

        if (empty || exercise == null) {
            setText(null);
            setGraphic(null);
        } else {
            controller.setExerciseNameLabel(exercise.getExerciseName());
            controller.setTargetMuscleLabel(exercise.getMuscle());
            setGraphic(root);
        }
    }


}
