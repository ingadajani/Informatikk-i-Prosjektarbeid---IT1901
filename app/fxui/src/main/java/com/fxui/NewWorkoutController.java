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

<<<<<<< HEAD:app/fxui/src/main/java/com/fxui/NewWorkoutController.java
import com.core.Exercise;
import com.core.enums.Force;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;

=======
>>>>>>> 0fa5f9c0202c068e0679bc2a8d23d14700c66779:app/fxui/src/main/java/com/gruppe25/NewWorkoutController.java
public class NewWorkoutController {

    // FXML FIELDS

    @FXML
    private ListView<Exercise> exerciseListView;

    @FXML
    private Label clockLabel;

    private DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    private LocalTime currentTimeTotal = LocalTime.of(0, 0, 0);

    // FXML METHODS

    /*
     * Denne metoden initialiserer ListView s.a man kan bruke egendefinerte FXML celler
     * Når man trykker på en celle, åpnes et nytt vindu der man skal kunne skrive inn KILO og REPS per sett.
     * SE [ExerciseSetsController]
     */

    @FXML
    private void initialize() {
        exerciseListView.setCellFactory(new Callback<ListView<Exercise>, ListCell<Exercise>>() { // Linje 40-45 generert ved hjelp av ChatGPT for å kunne lage egendefinerte ListView Celler
            @Override
            public ListCell<Exercise> call(ListView<Exercise> listView) {
                return new ExerciseListCell(false);
            }
        });

        startClock();

<<<<<<< HEAD:app/fxui/src/main/java/com/fxui/NewWorkoutController.java
        exerciseListView.getItems().add(new Exercise("Push-ups", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH));
        exerciseListView.getItems().add(new Exercise("Jogging", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH));
=======
        exerciseListView.getItems().add(new Exercise("Push-ups", "Chest"));
        exerciseListView.getItems().add(new Exercise("Jogging", "Legs"));
>>>>>>> 0fa5f9c0202c068e0679bc2a8d23d14700c66779:app/fxui/src/main/java/com/gruppe25/NewWorkoutController.java

        // DENNE KODEN ÅPNER NYTT VINDU MED SETS FOR ØVELSEN NÅR MAN TRYKKER PÅ CELLE-ELEMENTET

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

    /*
     * Åpner et nytt vindu med exercises,
     * her skal alle exercises i databasen vises.
     * Når man trykker på en øvelse i databasen, legges den til i nåværende økt
     */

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

    // TODO //

    @FXML
    void handleHelpClick() {

    }

    /* 
     * void handleCloseButton() åpner et nytt vindu der brukeren må
     * ta enda en avgjørelse på om man vil avslutte økten uten lagring, eller
     * om man vil lagre økten og avslutte.
     */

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

    // METODER

    public void addExerciseToWorkoutSession(Exercise exercise) {
        exerciseListView.getItems().add(exercise);
    }

    // Kode som inkrementerer med 1 hvert sekund, og oppdaterer "clockLabel"
    // kontinuerlig (Klokke)

    /*
     * TODO:
     * 
     * Må kunne lagre endelig klokkeslett når brukeren lukker og lagrer økten sin.
     */

    private void startClock() { // DENNE ER GENERERT VED HJELP AV CHATGPT
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            currentTimeTotal = currentTimeTotal.plusSeconds(1);
            clockLabel.setText(currentTimeTotal.format(timeFormatter));
        }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }
}
