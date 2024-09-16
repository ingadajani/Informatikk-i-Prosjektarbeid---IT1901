package com.gruppe25;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.util.Callback;

public class newWorkoutController {
    

    //FXML FIELDS

    @FXML
    private ListView<Exercise> exerciseListView;

    //FXML METHODS

    @FXML
    private void initialize() {
        exerciseListView.setCellFactory(new Callback<ListView<Exercise>, ListCell<Exercise>>() {
            @Override
            public ListCell<Exercise> call(ListView<Exercise> listView) {
                return new CustomListCell();
            }
        });


        exerciseListView.getItems().add(new Exercise("Push-ups", "Chest"));
    exerciseListView.getItems().add(new Exercise("Jogging", "Legs"));
    }

    @FXML
    void handleAddExercise() {

    }

    @FXML
    void handleHelpClick() {
        
    }
}
