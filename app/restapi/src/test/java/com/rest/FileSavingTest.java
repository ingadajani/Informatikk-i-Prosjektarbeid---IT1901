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
        // Create temporary files for testing and log their paths
        userFile = Files.createTempFile("UsersTest", ".csv");
        sessionFile = Files.createTempFile("WorkoutSessionsTest", ".csv");
        exerciseFile = Files.createTempFile("WorkoutExercisesTest", ".csv");
        setFile = Files.createTempFile("WorkoutSetsTest", ".csv");

        System.out.println("Created temporary files: ");
        System.out.println("User file path: " + userFile.toString());
        System.out.println("Session file path: " + sessionFile.toString());
        System.out.println("Exercise file path: " + exerciseFile.toString());
        System.out.println("Set file path: " + setFile.toString());

        // Pass the temporary file paths to the FileSaving constructor
        fileSaving = new FileSaving(userFile.toString(), sessionFile.toString(), exerciseFile.toString(), setFile.toString());
    }

    @Test
    public void testSaveAndLoadUser() throws IOException {
        User user = new User("john_doe", "password123", "john@example.com", "John Doe");
        fileSaving.saveUser(user);

        assertTrue(Files.size(userFile) > 0, "User file should not be empty after saving a user.");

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

        // Check if the session file has been written to
        assertTrue(Files.size(sessionFile) > 0, "Session file should not be empty after saving a session.");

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

        // Check if the exercise file has been written to
        assertTrue(Files.size(exerciseFile) > 0, "Exercise file should not be empty after saving an exercise.");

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
        // Save a workout set
        Exercise exercise = new Exercise("Push-up", Purpose.ARMS, Mechanics.COMPOUND, Force.PUSH);
        WorkoutSet workoutSet = new WorkoutSet(exercise, 50, 10);
        fileSaving.saveWorkoutSet(workoutSet, 1001);

        // Check if the set file has been written to
        assertTrue(Files.size(setFile) > 0, "Set file should not be empty after saving a workout set.");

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
        Files.deleteIfExists(userFile);
        Files.deleteIfExists(sessionFile);
        Files.deleteIfExists(exerciseFile);
        Files.deleteIfExists(setFile);
        System.out.println("Temporary files deleted.");
    }
}
