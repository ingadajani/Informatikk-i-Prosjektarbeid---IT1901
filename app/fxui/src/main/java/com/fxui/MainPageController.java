package com.fxui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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

import java.io.IOException;
import java.util.Optional;

import com.core.Exercise;
import com.core.User;
import com.fxui.util.GetUser;


public class MainPageController {

    @FXML
    private Button newWorkoutButton;

    @FXML
    private Button repeatWorkoutButton;

    @FXML
    private ListView<Exercise> exerciseDatabaseListView;

    private User user;

    @FXML
    void initialize() {
        this.user = GetUser.getUser();
        
        // DENNE KODEBLOKKEN BLE GENERERT VED HJELP AV CHATGPT

        exerciseDatabaseListView.setCellFactory(new Callback<ListView<Exercise>, ListCell<Exercise>>() {
            @Override
            public ListCell<Exercise> call(ListView<Exercise> listView) {
                return new ExerciseListCell(false);
            }
        });

        // SLUTT PÅ GENERERT KODEBLOKK

        // Må lage en metode for å laste inn alle øvelser i databasen

        exerciseDatabaseListView.setItems(getExerciseDatabase());

    }

    /*
     * TODO:
     * 
     * Hele denne FXML filen må implementeres ferdig,
     * ØVELSER, INNSTILLINGER og PROFIL
     * Disse må da også ha egne klasser og core-logikk samt lagringslogikk
     */

    @FXML
    void handleHelpClick() {

    }

    @FXML
    void handleNewWorkoutButton() {
        try {

            RepsAndRecordsUI.setRoot("newWorkoutData");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleRepeatWorkoutButton() {
        try {

            RepsAndRecordsUI.setRoot("workoutList");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    private ObservableList<Exercise> getExerciseDatabase() {

        return FXCollections.observableArrayList(GetUser.getUser().getExerciseDatabase());
    }
    @FXML
    private void handleAddNewExercise() throws IOException {
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("exerciseList.fxml"));
        Parent root = loader.load();

        ExerciseListController exerciseListController = loader.getController();
        exerciseListController.handleAddNewExercise();

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.show();

    }
}
