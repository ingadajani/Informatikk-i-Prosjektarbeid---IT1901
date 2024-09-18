package com.gruppe25;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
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
        // Må lage en metode for å laste inn alle øvelser i databasen

        // exerciseListView.setItems(ExerciseRepository.getAllExercises());


        exerciseListView.getItems().add(new Exercise("Benkpress", "Chest"));
        exerciseListView.getItems().add(new Exercise("Squat", "Legs"));

        // Denne legger celle-elementet til i workout listen.
        exerciseListView.setOnMouseClicked(event -> {
            Exercise selectedExercise = exerciseListView.getSelectionModel().getSelectedItem();
            if (selectedExercise != null) {
                newWorkoutController.addExerciseToWorkoutSession(selectedExercise);
                closeWindow();
            }
        });
    }

    /*
     * TODO:
     * 
     * Implementere de to metodene under.
     */
    
    @FXML
    void handleCloseButton() {
        closeWindow();
    }
    
    @FXML
    void handleAddNewExercise() {
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("newExercise.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.initModality(Modality.NONE);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void setNewWorkoutController(NewWorkoutController newWorkoutController) {
        this.newWorkoutController = newWorkoutController;
    }


    private void closeWindow() {
        Stage stage = (Stage) exerciseListView.getScene().getWindow();
        stage.close();
    }
}
