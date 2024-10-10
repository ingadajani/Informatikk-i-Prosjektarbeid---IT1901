package com.fxui;

import com.core.User;
import com.core.WorkoutSession;
import com.fxui.util.GetUser;
import com.fxui.util.LoadPage;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.util.Callback;


public class WorkoutListController {
    

    @FXML
    private ListView<WorkoutSession> workoutListView;

    @FXML
    private Hyperlink closeButton;


    public void initialize() {

        // DENNE KODEBLOKKEN BLE GENERERT VED HJELP AV CHATGPT

         workoutListView.setCellFactory(new Callback<ListView<WorkoutSession>, ListCell<WorkoutSession>>() {
            @Override
            public ListCell<WorkoutSession> call(ListView<WorkoutSession> listView) {
                return new WorkoutListCell(false);
            }
        });

        // SLUTT PÅ GENERERT KODEBLOKK

        workoutListView.setPlaceholder(new Label("No workouts saved yet"));

        // Må lage en metode for å laste inn alle øvelser i databasen

        workoutListView.setItems(getSessions());

        
        workoutListView.setOnMouseClicked(event -> {
            WorkoutSession selectedWorkout = workoutListView.getSelectionModel().getSelectedItem();
            if (selectedWorkout != null) {
                // Når man klikker på en tidligere workout så lager man en ny en:
                User user = GetUser.getUser();
                WorkoutSession newSession = new WorkoutSession(selectedWorkout);

                user.addSession(newSession);

                DirectUserManagerAccess.getInstance().setCurrentWorkoutSession(newSession);
                LoadPage.loadPage("newWorkout");
            }
        });        
    }

    @FXML
    void handleCloseButton() {
        LoadPage.loadPage("mainPage");
    }

    // Method for loading all workout sessions:

    private ObservableList<WorkoutSession> getSessions() {
        return FXCollections.observableArrayList(GetUser.getUser().getSessions());
    }
}

