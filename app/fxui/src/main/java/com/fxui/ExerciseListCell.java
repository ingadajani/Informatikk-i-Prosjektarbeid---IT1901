package com.gruppe25;

import java.io.IOException;

<<<<<<< HEAD:app/fxui/src/main/java/com/fxui/ExerciseListCell.java
import com.core.Exercise;

=======
>>>>>>> 0fa5f9c0202c068e0679bc2a8d23d14700c66779:app/fxui/src/main/java/com/gruppe25/ExerciseListCell.java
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
            controller.setExerciseNameLabel(exercise.getName());
            controller.setTargetMuscleLabel(exercise.getMuscle());
            setGraphic(root);
        }
    }


}
