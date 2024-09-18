package com.gruppe25;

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

<<<<<<< HEAD:app/fxui/src/main/java/com/fxui/ExerciseSetsController.java
import com.core.Exercise;
import com.core.WorkoutSet;
import com.core.enums.Force;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;

=======
>>>>>>> 0fa5f9c0202c068e0679bc2a8d23d14700c66779:app/fxui/src/main/java/com/gruppe25/ExerciseSetsController.java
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

        warmupListView.setCellFactory(new Callback<ListView<WorkoutSet>, ListCell<WorkoutSet>>() {
            @Override
            public ListCell<WorkoutSet> call(ListView<WorkoutSet> listView) {
                return new ExerciseRepsListCell();
            }
        });

<<<<<<< HEAD:app/fxui/src/main/java/com/fxui/ExerciseSetsController.java
        warmupListView.getItems().add(new WorkoutSet(new Exercise("Benkpress", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH), 20, 10));
=======
        warmupListView.getItems().add(new WorkoutSet(new Exercise("Benkpress", "Chest"), 20, 10));
>>>>>>> 0fa5f9c0202c068e0679bc2a8d23d14700c66779:app/fxui/src/main/java/com/gruppe25/ExerciseSetsController.java

        worksetListView.setCellFactory(new Callback<ListView<WorkoutSet>, ListCell<WorkoutSet>>() {
            @Override
            public ListCell<WorkoutSet> call(ListView<WorkoutSet> listView) {
                return new ExerciseRepsListCell();
            }
        });

<<<<<<< HEAD:app/fxui/src/main/java/com/fxui/ExerciseSetsController.java
        worksetListView.getItems().add(new WorkoutSet(new Exercise("Benkpress", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH), 0, 0));
=======
        worksetListView.getItems().add(new WorkoutSet(new Exercise("Benkpress", "Chest"), 0, 0));
>>>>>>> 0fa5f9c0202c068e0679bc2a8d23d14700c66779:app/fxui/src/main/java/com/gruppe25/ExerciseSetsController.java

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
