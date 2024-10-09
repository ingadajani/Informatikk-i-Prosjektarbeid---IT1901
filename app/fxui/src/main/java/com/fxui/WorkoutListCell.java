package com.fxui;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

import com.core.WorkoutSession;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;

public class WorkoutListCell extends ListCell<WorkoutSession> {

    // TODO: Denne klassen kan flyttes over til fxutility mappe
    
    private HBox root;
    private WorkoutComponentController controller;

    public WorkoutListCell(boolean hideRemoveButton) {
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("workoutListComponent.fxml"));
            root = loader.load();
            controller = loader.getController();

            if (hideRemoveButton) {
                controller.workoutListVersion();
            }

            controller.getRemoveButton().setOnAction(e -> {
                getListView().getItems().remove(getItem());
            });
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void updateItem(WorkoutSession workoutSession, boolean empty) {
        super.updateItem(workoutSession, empty);

        if (empty || workoutSession == null) {
            setText(null);
            setGraphic(null);
        } else {
            controller.setWorkoutNameLabel(workoutSession.getName());
            controller.setDateLabel(workoutSession.getDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")).toString());
            controller.setHoursAndMinutesLabel(workoutSession.getDate().format(DateTimeFormatter.ofPattern("HH:mm")).toString());
            setGraphic(root);
        }
    }


}
