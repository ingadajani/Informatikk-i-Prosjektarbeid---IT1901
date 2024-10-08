package com.fxui;

import java.io.IOException;
import java.util.List;

import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;
import com.fxui.util.GetUser;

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

        // Må lage en metode for å laste inn alle øvelser i databasen

        workoutListView.setItems(getSessions());

        
        workoutListView.setOnMouseClicked(event -> {
            WorkoutSession selectedWorkout = workoutListView.getSelectionModel().getSelectedItem();
            if (selectedWorkout != null) {
                
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("newWorkout.fxml"));
                    Parent root = loader.load();
        
                    NewWorkoutController newWorkoutController = loader.getController();
                    
                    newWorkoutController.loadWorkoutSession(selectedWorkout);
                    
                    // DENNE KODEBLOKKEN BLE GENERERT VED HJELP AV CHATGPT
                    Stage stage = new Stage();
                    stage.setScene(new Scene(root));
                    stage.initModality(Modality.APPLICATION_MODAL); 
                    stage.show();
                    // SLUTT PÅ KODEBLOKK GENERERT VED HJELP AV CHATGPT
        
                } catch (IOException e) {
                    e.printStackTrace();
                }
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
    
    
    public void addWorkoutToSessions(WorkoutSession workout) {
        workoutListView.getItems().add(workout);
    }


    private void closeWindow() {
        Stage stage = (Stage) workoutListView.getScene().getWindow();
        stage.close();
    }

    // Method for loading all workout sessions:

    private ObservableList<WorkoutSession> getSessions() {

        return FXCollections.observableArrayList(GetUser.getUser().getSessions());
    }
}

