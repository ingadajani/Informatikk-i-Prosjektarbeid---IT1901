package com.gruppe25;

import java.io.IOException;

<<<<<<< HEAD:app/fxui/src/main/java/com/fxui/ExerciseRepsListCell.java
import com.core.WorkoutSet;

=======
>>>>>>> 0fa5f9c0202c068e0679bc2a8d23d14700c66779:app/fxui/src/main/java/com/gruppe25/ExerciseRepsListCell.java
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;

public class ExerciseRepsListCell extends ListCell<WorkoutSet> {
    

    // TODO: Kan flytte denne klassen over til fxutility mappe //

    private HBox root;
    private RepsAndKilosComponentController controller;


    public ExerciseRepsListCell() {
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("repsAndKilosComponent.fxml"));
            root = loader.load();
            controller = loader.getController();

            controller.getRemoveButton().setOnAction(e -> {
                getListView().getItems().remove(getItem());
            });
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void updateItem(WorkoutSet workoutSet, boolean empty) {
        super.updateItem(workoutSet, empty);

        if (empty || workoutSet == null) {
            setText(null);
            setGraphic(null);
        } else {
            controller.setKilosLabel(String.valueOf(workoutSet.getKilos()));
            controller.setRepsLabel(String.valueOf(workoutSet.getReps()));
            setGraphic(root);
        }
    }


}
