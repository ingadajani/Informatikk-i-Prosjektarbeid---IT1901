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
import java.io.IOException;

import com.core.Exercise;
import com.core.User;
import com.fxui.util.GetUser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.util.Callback;

public class MainPageController {

    @FXML
    private Button newWorkoutButton;

    @FXML
    private Button repeatWorkoutButton;

    @FXML
    private ListView<Exercise> exerciseDatabaseListView;

    @FXML
    void initialize() {
        
        // DENNE KODEBLOKKEN BLE GENERERT VED HJELP AV CHATGPT

        exerciseDatabaseListView.setCellFactory(new Callback<ListView<Exercise>, ListCell<Exercise>>() {
            @Override
            public ListCell<Exercise> call(ListView<Exercise> listView) {
                return new ExerciseListCell<Exercise>(false);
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

    /**
     * Button that allows the user to create a new workout.
     */

    @FXML
    void handleNewWorkoutButton() {
        try {
            RepsAndRecordsUI.setRoot("newWorkoutData");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Button that opens a new instance where the user
     * has the option of repeating a previously saved exercise.
     */

    @FXML
    void handleRepeatWorkoutButton() {

    }

    /**
     * Method that converts a List<Exercise> to ObservableList<Exercise> so JavaFX
     * understands how to add and remove from the exercise ListView.
     * 
     * @return ObservableList<Exercise>
     */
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
