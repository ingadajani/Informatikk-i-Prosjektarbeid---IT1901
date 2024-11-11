package com.fxui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class WorkoutComponentControllerTest extends ApplicationTest {

    private WorkoutComponentController controller;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("com/fuxi/workoutListComponent.fxml")); // ensure correct path
        loader.setControllerFactory(c -> {
            controller = new WorkoutComponentController();
            return controller;
        });
        stage.setScene(new Scene(loader.load()));
        stage.show();
    }

    @BeforeEach
    public void setUp() {
        // Any setup before each test, like resetting labels if needed
    }

    @Test
    public void testSetWorkoutNameLabel() {
        controller.setWorkoutNameLabel("Workout 1");
        Label workoutNameLabel = controller.getWorkoutNameLabel();
        assertEquals("Workout 1", workoutNameLabel.getText());
    }

    @Test
    public void testSetDateLabel() {
        controller.setDateLabel("2024-11-05");
        Label dateLabel = controller.getDateLabel();
        assertEquals("2024-11-05", dateLabel.getText());
    }

    @Test
    public void testSetHoursAndMinutesLabel() {
        controller.setHoursAndMinutesLabel("1h 30m");
        Label hoursAndMinutesLabel = controller.getHoursAndMinutesLabel();
        assertEquals("1h 30m", hoursAndMinutesLabel.getText());
    }


}