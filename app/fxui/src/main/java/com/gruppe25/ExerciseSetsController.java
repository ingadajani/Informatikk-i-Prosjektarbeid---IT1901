package com.gruppe25;

import javafx.fxml.FXML;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.util.Callback;

public class ExerciseSetsController {
    

    @FXML
    private ListView<WorkoutSet> warmupListView;

    @FXML
    private ListView<WorkoutSet> worksetListView;

    private NewWorkoutController newWorkoutController;

    public void initialize() {

        warmupListView.setCellFactory(new Callback<ListView<WorkoutSet>, ListCell<WorkoutSet>>() {
            @Override
            public ListCell<WorkoutSet> call(ListView<WorkoutSet> listView) {
                return new ExerciseRepsListCell();
            }
        });

        warmupListView.getItems().add(new WorkoutSet(new Exercise("Benkpress", "Chest"), 20, 10));

        worksetListView.setCellFactory(new Callback<ListView<WorkoutSet>, ListCell<WorkoutSet>>() {
            @Override
            public ListCell<WorkoutSet> call(ListView<WorkoutSet> listView) {
                return new ExerciseRepsListCell();
            }
        });

        worksetListView.getItems().add(new WorkoutSet(new Exercise("Benkpress", "Chest"), 0, 0));
    }

    public void setNewWorkoutController(NewWorkoutController newWorkoutController) {
        this.newWorkoutController = newWorkoutController;
    }

    @FXML
    void handleReturnButton() {
        Stage stage = (Stage) warmupListView.getScene().getWindow();
        stage.close();
    }
}
