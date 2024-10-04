package com.fxui;

import java.io.IOException;
<<<<<<< HEAD
=======
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.util.Callback;
import javafx.scene.control.ListView;
import javafx.scene.control.ListCell;


import com.core.Exercise;
>>>>>>> 096c6c7576711bd4f73d4933af71570f52b807ae
import com.core.User;
import com.fxui.util.GetUser;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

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

    }
    private ObservableList<Exercise> getExerciseDatabase() {

        return FXCollections.observableArrayList(GetUser.getUser().getExerciseDatabase());
    }
}
