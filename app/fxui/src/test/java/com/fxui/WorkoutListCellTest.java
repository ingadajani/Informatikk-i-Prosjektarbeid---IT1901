package com.fxui;

import com.core.WorkoutSession;

import com.core.enums.*;
import javafx.embed.swing.JFXPanel;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class WorkoutListCellTest {

    @BeforeAll
    public static void initToolkit() {
        // Initialize JavaFX toolkit
        new JFXPanel();
    }

    @Test
    public void testConstructor_hideRemoveButton() {
        WorkoutComponentController mockController = Mockito.mock(WorkoutComponentController.class);
        Button mockButton = new Button();
        when(mockController.getRemoveButton()).thenReturn(mockButton);

        WorkoutListCell cell = new WorkoutListCell(true);

        assertNotNull(cell, "WorkoutListCell should initialize without errors");
    }

    @Test
    public void testUpdateItem_withValidWorkoutSession() {
        WorkoutComponentController mockController = Mockito.mock(WorkoutComponentController.class);
        Label nameLabel = new Label();
        Label dateLabel = new Label();
        Label timeLabel = new Label();
        when(mockController.getWorkoutNameLabel()).thenReturn(nameLabel);
        when(mockController.getDateLabel()).thenReturn(dateLabel);
        when(mockController.getHoursAndMinutesLabel()).thenReturn(timeLabel);

        WorkoutListCell cell = new WorkoutListCell(false);

        WorkoutSession workoutSession = new WorkoutSession("Morning Run", Type.CARDIO, Intensity.HIGH, LocalDateTime.of(2024, 11, 5, 8, 30));
        cell.updateItem(workoutSession, false);

        assertEquals("Morning Run", nameLabel.getText(), "Workout name should be set");
        assertEquals("2024-11-05", dateLabel.getText(), "Date label should be correctly formatted");
        assertEquals("08:30", timeLabel.getText(), "Time label should display the correct time");
    }

    @Test
    public void testUpdateItem_withEmptyWorkoutSession() {
        WorkoutComponentController mockController = Mockito.mock(WorkoutComponentController.class);
        Label nameLabel = new Label();
        Label dateLabel = new Label();
        Label timeLabel = new Label();
        when(mockController.getWorkoutNameLabel()).thenReturn(nameLabel);
        when(mockController.getDateLabel()).thenReturn(dateLabel);
        when(mockController.getHoursAndMinutesLabel()).thenReturn(timeLabel);

        WorkoutListCell cell = new WorkoutListCell(false);

        cell.updateItem(null, true);

        assertNull(nameLabel.getText(), "Name label should be null for empty items");
        assertNull(dateLabel.getText(), "Date label should be null for empty items");
        assertNull(timeLabel.getText(), "Time label should be null for empty items");
    }
}