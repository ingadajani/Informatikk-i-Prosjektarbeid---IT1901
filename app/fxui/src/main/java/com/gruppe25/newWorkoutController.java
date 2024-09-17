package com.gruppe25;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.util.Callback;

public class NewWorkoutController {
    

    //FXML FIELDS

    @FXML
    private ListView<Exercise> exerciseListView;

    //FXML METHODS

    @FXML
    private void initialize() {
        exerciseListView.setCellFactory(new Callback<ListView<Exercise>, ListCell<Exercise>>() {
            @Override
            public ListCell<Exercise> call(ListView<Exercise> listView) {
                return new CustomListCell(false);
            }
        });


        exerciseListView.getItems().add(new Exercise("Push-ups", "Chest"));
        exerciseListView.getItems().add(new Exercise("Jogging", "Legs"));

        // exerciseListView.setOnMouseClicked(event -> {
        //     Exercise selectedExercise = exerciseListView.getSelectionModel().getSelectedItem();
        //     if (selectedExercise != null) {

        //         try {
        //         FXMLLoader loader = new FXMLLoader(getClass().getResource("exercise.fxml"));
        //         Parent root = loader.load();

        //         ExerciseController exerciseController = loader.getController();

        //         Stage stage = new Stage();
        //         stage.setScene(new Scene(root));
        //         stage.show();

        //         } catch (IOException e) {
        //             e.printStackTrace();
        //         }
        //     }
        // });
    }

    public void addExerciseToWorkoutSession(Exercise exercise) {
        exerciseListView.getItems().add(exercise);
    }


    @FXML
    private void handleAddExercise() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("exerciseList.fxml"));
        Parent root = loader.load();

        ExerciseListController exerciseListController = loader.getController();
        exerciseListController.setNewWorkoutController(this);

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();

    }

    @FXML
    void handleHelpClick() {
        
    }

    @FXML
    void handleCloseButton() {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("closeOverlay.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
