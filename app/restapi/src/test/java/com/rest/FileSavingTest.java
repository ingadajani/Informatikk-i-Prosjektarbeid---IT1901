package com.rest;

import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.nio.file.*;
import java.util.*;

import org.junit.jupiter.api.*;

import com.core.*;
import com.core.enums.*;

public class FileSavingTest {

    private FileSaving fileSaving;

    private Path userFile;
    private Path sessionFile;
    private Path exerciseFile;
    private Path setFile;

    @BeforeEach
    public void setup() throws IOException {
        fileSaving = new FileSaving();
        // Create temporary files for testing
        userFile = Files.createTempFile("Users", ".csv");
        sessionFile = Files.createTempFile("WorkoutSessions", ".csv");
        exerciseFile = Files.createTempFile("WorkoutExercises", ".csv");
        setFile = Files.createTempFile("WorkoutSets", ".csv");
    
        // Initialize FileSaving with the temporary file paths
        fileSaving.setUserFilePath(userFile.toString());
        fileSaving.setSessionFilePath(sessionFile.toString());
        fileSaving.setExerciseFilePath(exerciseFile.toString());
        fileSaving.setSetFilePath(setFile.toString());
    }

    @Test
    public void testSaveAndLoadUser() throws IOException {
        // Save a user
        User user = new User(1, "john_doe", "password123", "john@example.com", "John Doe");
        fileSaving.saveUser(user);

        // Load users
        List<User> users = fileSaving.loadAllUsers();
        assertEquals(1, users.size(), "There should be one user loaded.");
        assertEquals("john_doe", users.get(0).getUsername(), "Username should be 'john_doe'.");
        assertEquals("password123", users.get(0).getPassword(), "Password should match.");
        assertEquals("john@example.com", users.get(0).getEmail(), "Email should match.");
        assertEquals("John Doe", users.get(0).getFullName(), "Full name should match.");
    }

    @Test
    public void testSaveAndLoadWorkoutSession() throws IOException {
        // Save a workout session
        WorkoutSession session = new WorkoutSession("Morning Session", Type.STRENGTH, Intensity.HIGH);
        fileSaving.saveWorkoutSession(session, 1);

        // Load workout sessions for user
        List<String> sessions = fileSaving.loadSessionsForUser(1);
        assertEquals(1, sessions.size(), "There should be one workout session for user 1.");
        assertTrue(sessions.get(0).contains("Morning Session"), "Session name should be 'Morning Session'.");
        assertTrue(sessions.get(0).contains("STRENGTH"), "Session type should be 'STRENGTH'.");
        assertTrue(sessions.get(0).contains("HIGH"), "Session intensity should be 'HIGH'.");
    }

    @Test
    public void testSaveAndLoadExercise() throws IOException {
        // Save an exercise
        Exercise exercise = new Exercise("Push-up", Purpose.ARMS, Mechanics.COMPOUND, Force.PUSH);
        fileSaving.saveExercise(exercise, 101);

        // Load exercises for a session
        List<String> exercises = fileSaving.loadExercisesForSession(101);
        assertEquals(1, exercises.size(), "There should be one exercise for session 101.");
        assertTrue(exercises.get(0).contains("Push-up"), "Exercise name should be 'Push-up'.");
        assertTrue(exercises.get(0).contains("ARMS"), "Purpose should be 'ARMS'.");
        assertTrue(exercises.get(0).contains("COMPOUND"), "Mechanics should be 'COMPOUND'.");
        assertTrue(exercises.get(0).contains("PUSH"), "Force should be 'PUSH'.");
    }

    @Test
    public void testSaveAndLoadWorkoutSet() throws IOException {
        Exercise exercise = new Exercise("Push-up", Purpose.ARMS, Mechanics.COMPOUND, Force.PUSH);
        // Save a workout set
        WorkoutSet workoutSet = new WorkoutSet(exercise, 50, 10);
        fileSaving.saveWorkoutSet(workoutSet, 1001);

        // Load workout sets for an exercise
        List<String> sets = fileSaving.loadWorkoutSetsForExercise(1001);
        assertEquals(1, sets.size(), "There should be one workout set for exercise 1001.");
        assertTrue(sets.get(0).contains("Push-up"), "Exercise name should be 'Push-up'.");
        assertTrue(sets.get(0).contains("50"), "Kilos lifted should be 50.");
        assertTrue(sets.get(0).contains("10"), "Reps should be 10.");
    }

    @AfterEach
    public void tearDown() throws IOException {
        // Clean up the temporary files after each test
        Files.deleteIfExists(Paths.get("Users.csv"));
        Files.deleteIfExists(Paths.get("WorkoutSessions.csv"));
        Files.deleteIfExists(Paths.get("WorkoutExercises.csv"));
        Files.deleteIfExists(Paths.get("WorkoutSets.csv"));
    }
}
