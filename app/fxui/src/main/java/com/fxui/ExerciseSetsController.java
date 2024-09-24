package com.fxui;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.util.Duration;

import java.time.LocalTime;
import java.time.format.*;

import com.core.Exercise;
import com.core.WorkoutSet;
import com.core.enums.Force;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;

public class ExerciseSetsController {
    

    @FXML
    private ListView<WorkoutSet> warmupListView;

    @FXML
    private ListView<WorkoutSet> worksetListView;

    @FXML
    private Label exerciseLabel;

    @FXML
    private Label clockLabel;

    private NewWorkoutController newWorkoutController;

    private DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    private LocalTime currentTime = LocalTime.of(0, 0, 0);

    // DENNE initialiserer ListView elementene med selvdefinerte celler.

    public void initialize() {

        // DENNE KODEBLOKKEN BLE GENERERT VED HJELP AV CHATGPT

        warmupListView.setCellFactory(new Callback<ListView<WorkoutSet>, ListCell<WorkoutSet>>() {
            @Override
            public ListCell<WorkoutSet> call(ListView<WorkoutSet> listView) {
                return new ExerciseRepsListCell();
            }
        });

        // SLUTT PÅ GENERERT KODEBLOKK

        warmupListView.getItems().add(new WorkoutSet(new Exercise("Benkpress", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH), 20, 10));

        // DENNE KODEBLOKKEN BLE GENERERT VED HJELP AV CHATGPT

        worksetListView.setCellFactory(new Callback<ListView<WorkoutSet>, ListCell<WorkoutSet>>() {
            @Override
            public ListCell<WorkoutSet> call(ListView<WorkoutSet> listView) {
                return new ExerciseRepsListCell();
            }
        });

        // SLUTT PÅ GENERERT KODEBLOKK

        worksetListView.getItems().add(new WorkoutSet(new Exercise("Benkpress", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH), 0, 0));

        startClock();
    }

    

    @FXML
    void handleReturnButton() {
        Stage stage = (Stage) warmupListView.getScene().getWindow();
        stage.close();
    }

    
    // METODER
    
    private void startClock() {  //Denne metoden er lik som i [NewWorkoutController]
       Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
           currentTime = currentTime.plusSeconds(1);
           clockLabel.setText(currentTime.format(timeFormatter));
       }));

       timeline.setCycleCount(Timeline.INDEFINITE);
       timeline.play();
   }
    public void setNewWorkoutController(NewWorkoutController newWorkoutController) {
        this.newWorkoutController = newWorkoutController;
    }
}
