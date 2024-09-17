package com.gruppe25;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.util.Callback;

public class ExerciseListController {
    

    @FXML
    private ListView<Exercise> exerciseListView;

    @FXML
    private Button addNewExerciseButton;

    @FXML
    private Hyperlink closeButton;

    private NewWorkoutController newWorkoutController;

    public void initialize() {

         exerciseListView.setCellFactory(new Callback<ListView<Exercise>, ListCell<Exercise>>() {
            @Override
            public ListCell<Exercise> call(ListView<Exercise> listView) {
                return new ExerciseListCell(true);
            }
        });
        // Load the saved exercises into the ListView
        // exerciseListView.setItems(ExerciseRepository.getAllExercises());
        exerciseListView.getItems().add(new Exercise("Benkpress", "Chest"));
        exerciseListView.getItems().add(new Exercise("Squat", "Legs"));

        // When an exercise is clicked, add it to the workout session
        exerciseListView.setOnMouseClicked(event -> {
            Exercise selectedExercise = exerciseListView.getSelectionModel().getSelectedItem();
            if (selectedExercise != null) {
                newWorkoutController.addExerciseToWorkoutSession(selectedExercise);
                closeWindow();
            }
        });
    }

    
    @FXML
    void handleCloseButton() {
        closeWindow();
    }
    
    @FXML
    void handleAddNewExercise() {
        
    }
    
    public void setNewWorkoutController(NewWorkoutController newWorkoutController) {
        this.newWorkoutController = newWorkoutController;
    }


    private void closeWindow() {
        Stage stage = (Stage) exerciseListView.getScene().getWindow();
        stage.close();
    }
}
