package com.gruppe25;

import java.io.IOException;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.util.Duration;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class NewWorkoutController {
    

    //FXML FIELDS

    @FXML
    private ListView<Exercise> exerciseListView;

    @FXML
    private Label clockLabel;

    private DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    
    private LocalTime currentTimeTotal = LocalTime.of(0, 0, 0);

    //FXML METHODS

    @FXML
    private void initialize() {
        exerciseListView.setCellFactory(new Callback<ListView<Exercise>, ListCell<Exercise>>() {
            @Override
            public ListCell<Exercise> call(ListView<Exercise> listView) {
                return new ExerciseListCell(false);
            }
        });

        startClock();


        exerciseListView.getItems().add(new Exercise("Push-ups", "Chest"));
        exerciseListView.getItems().add(new Exercise("Jogging", "Legs"));

        exerciseListView.setOnMouseClicked(event -> {
            Exercise selectedExercise = exerciseListView.getSelectionModel().getSelectedItem();
            if (selectedExercise != null) {

                try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("exerciseSets.fxml"));
                Parent root = loader.load();

                ExerciseSetsController exerciseSetsController = loader.getController();
                exerciseSetsController.setNewWorkoutController(this);

                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.initModality(Modality.NONE);
                stage.show();

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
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

    private void startClock() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            currentTimeTotal = currentTimeTotal.plusSeconds(1);
            clockLabel.setText(currentTimeTotal.format(timeFormatter));
        }));

        // Run the timeline indefinitely
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
}
