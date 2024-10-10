package com.fxui;

import java.io.IOException;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.util.Duration;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;

public class NewWorkoutController {

    // FXML FIELDS

    @FXML
    private ListView<WorkoutSessionExercise> exerciseListView;

    @FXML
    private Label clockLabel;

    @FXML
    private Button newWorkoutButton;

    @FXML
    private Hyperlink workoutCloseButton;

    private DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    private LocalTime currentTimeTotal = LocalTime.of(0, 0, 0);

    private WorkoutSessionExercise selectedExercise;

    // FXML METHODS

    /*
     * Denne metoden initialiserer ListView s.a man kan bruke egendefinerte FXML celler
     * Når man trykker på en celle, åpnes et nytt vindu der man skal kunne skrive inn KILO og REPS per sett.
     * SE [ExerciseSetsController]
     */

    @FXML
    private void initialize() {

        // DENNE KODEBLOKKEN BLE GENERERT VED HJELP AV CHATGPT

        exerciseListView.setCellFactory(new Callback<ListView<WorkoutSessionExercise>, ListCell<WorkoutSessionExercise>>() {
            @Override
            public ListCell<WorkoutSessionExercise> call(ListView<WorkoutSessionExercise> listView) {
                return new ExerciseListCell<WorkoutSessionExercise>(false);
            }
        });

        exerciseListView.setPlaceholder(new Label("Add a workout!"));

        // SLUTT PÅ GENERERT KODEBLOKK

        exerciseListView.setItems(getWorkoutSessionExercises());
        
        startClock();

        exerciseListView.setOnMouseClicked(event -> {
            selectedExercise = exerciseListView.getSelectionModel().getSelectedItem();
            if (selectedExercise != null) {

                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("exerciseSets.fxml"));
                    Parent root = loader.load();

                    ExerciseSetsController exerciseSetsController = loader.getController();
                    exerciseSetsController.setNewWorkoutController(this);
                    exerciseSetsController.completeInitialization();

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

            CloseOverlayController controller = loader.getController();
            controller.setSessionDurationTime(this.currentTimeTotal);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // METODER

    public void addExerciseToWorkoutSession(WorkoutSessionExercise exercise) {
        WorkoutSession session = DirectUserManagerAccess.getInstance().getCurrentWorkoutSession();
        session.addExerciseToWorkout(exercise);

        refreshListView();
    }

    public WorkoutSessionExercise getSelectedExercise() {
        return selectedExercise;
    }

    public void refreshListView() {
        exerciseListView.setItems(getWorkoutSessionExercises());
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

    private ObservableList<WorkoutSessionExercise> getWorkoutSessionExercises() {
        return FXCollections.observableArrayList(DirectUserManagerAccess.getInstance().getCurrentWorkoutSession().getExerciseList());
    }
}
