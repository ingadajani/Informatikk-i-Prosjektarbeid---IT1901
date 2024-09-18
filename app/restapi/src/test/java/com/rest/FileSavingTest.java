package com.rest;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;


import com.core.*;
import com.core.enums.*;
import com.rest.FileSaving;
import com.rest.FileSavingAPI;

public class FileSavingTest {

    private static final String FILE_PATH = "workoutsTest.csv";
    private FileSavingAPI fileSaving;

    @BeforeEach
    public void setup() {
        fileSaving = new FileSaving();
        // Clear the CSV file before each test to avoid test contamination
        try {
            Files.deleteIfExists(Paths.get(FILE_PATH));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testSaveWorkoutSession() throws IOException {
        // Create a user and add a workout session
        User user = new User("john_doe", "password123");
        WorkoutSession session = new WorkoutSession("Morning Workout", Type.STRENGTH, Intensity.HIGH);
        Exercise exercise = new Exercise("Push-up", Purpose.ARMS, Mechanics.COMPOUND, Force.PUSH);
        WorkoutSet set = new WorkoutSet(exercise, 50, 10);

        session.addWorkoutSet(set);
        user.addSession(session);

        // Save user data to file
        fileSaving.saveToFile(user);

        // Verify that the file is created
        assertTrue( "CSV file should be created.", Files.exists(Paths.get(FILE_PATH)));

        // Verify that the saved data is correct by loading it back
        Map<String, List<String>> loadedData = fileSaving.loadExistingData();
        assertTrue( "User 'john_doe' should exist in the file.",loadedData.containsKey("john_doe"));
        
        List<String> userData = loadedData.get("john_doe");
        assertEquals("There should be one workout session for 'john_doe'.",1, userData.size());

        // Verify the content of the saved session
        String sessionData = userData.get(0);
        assertTrue( "Session name should be 'Morning Workout'.",sessionData.contains("Morning Workout"));
        assertTrue("Exercise 'Push-up' should be saved.",sessionData.contains("Push-up"));
        assertTrue("Kilos lifted should be 50.",sessionData.contains("50"));
        assertTrue( "Reps should be 10.",sessionData.contains("10"));
    }

    @Test
    public void testSaveMultipleSessionsForSameUser() throws IOException {
        // Create a user with multiple workout sessions
        User user = new User("jane_doe", "securePassword");
        
        // First session
        WorkoutSession session1 = new WorkoutSession("Evening Workout", Type.CARDIO, Intensity.MEDIUM);
        Exercise exercise1 = new Exercise("Running", Purpose.STAMINA, Mechanics.COMPOUND, Force.PUSH);
        WorkoutSet set1 = new WorkoutSet(exercise1, 0, 30); // No weight, just 30 minutes of running
        session1.addWorkoutSet(set1);
        user.addSession(session1);
        
        // Second session
        WorkoutSession session2 = new WorkoutSession("Strength Training", Type.STRENGTH, Intensity.HIGH);
        Exercise exercise2 = new Exercise("Deadlift", Purpose.LEGS, Mechanics.COMPOUND, Force.PULL);
        WorkoutSet set2 = new WorkoutSet(exercise2, 100, 5);
        session2.addWorkoutSet(set2);
        user.addSession(session2);

        // Save user data to file
        fileSaving.saveToFile(user);

        // Verify that the saved data is correct by loading it back
        Map<String, List<String>> loadedData = fileSaving.loadExistingData();
        assertTrue("User 'jane_doe' should exist in the file.",loadedData.containsKey("jane_doe") );
        
        List<String> userData = loadedData.get("jane_doe");
        assertEquals("There should be two workout sessions for 'jane_doe'.",2, userData.size() );

        // Verify the content of the saved sessions
        String sessionData1 = userData.get(0);
        String sessionData2 = userData.get(1);
        assertTrue( "First session should be 'Evening Workout'." , sessionData1.contains("Evening Workout"));
        assertTrue("Second session should be 'Strength Training'." , sessionData2.contains("Strength Training") );
    }

    @Test
    public void testMultipleUsers() throws IOException {
        // Create two users with workout sessions
        User user1 = new User("john_doe", "password123");
        User user2 = new User("jane_doe", "securePassword");

        // John's session
        WorkoutSession johnSession = new WorkoutSession("John's Morning Session", Type.STRENGTH, Intensity.HIGH);
        Exercise johnExercise = new Exercise("Bench Press", Purpose.ARMS, Mechanics.COMPOUND, Force.PUSH);
        WorkoutSet johnSet = new WorkoutSet(johnExercise, 60, 8);
        johnSession.addWorkoutSet(johnSet);
        user1.addSession(johnSession);

        // Jane's session
        WorkoutSession janeSession = new WorkoutSession("Jane's Evening Session", Type.CARDIO, Intensity.MEDIUM);
        Exercise janeExercise = new Exercise("Cycling", Purpose.STAMINA, Mechanics.COMPOUND, Force.PULL);
        WorkoutSet janeSet = new WorkoutSet(janeExercise, 0, 45); // No weight, just 45 minutes of cycling
        janeSession.addWorkoutSet(janeSet);
        user2.addSession(janeSession);

        // Save both users' data
        fileSaving.saveToFile(user1);
        fileSaving.saveToFile(user2);

        WorkoutSession johnSession2 = new WorkoutSession("John's Morning Session", Type.STRENGTH, Intensity.HIGH);
        Exercise johnExercise2 = new Exercise("Bench Press", Purpose.ARMS, Mechanics.COMPOUND, Force.PUSH);
        WorkoutSet johnSet2 = new WorkoutSet(johnExercise, 60, 8);
        johnSession.addWorkoutSet(johnSet);
        user1.addSession(johnSession);

        fileSaving.saveToFile(user1);

        // Verify both users are saved correctly
        Map<String, List<String>> loadedData = fileSaving.loadExistingData();
        assertTrue( "User 'john_doe' should exist in the file.",loadedData.containsKey("john_doe"));
        assertTrue("User 'jane_doe' should exist in the file.",loadedData.containsKey("jane_doe") );

        // Verify session content for each user
        String johnSessionData = loadedData.get("john_doe").get(0);
        assertTrue( "John's session should be saved.",johnSessionData.contains("John's Morning Session"));

        String janeSessionData = loadedData.get("jane_doe").get(0);
        assertTrue( "Jane's session should be saved.",janeSessionData.contains("Jane's Evening Session"));
    }

    @AfterEach
    public void tearDown() throws IOException {
        // Clean up after each test by deleting the file
        Files.deleteIfExists(Paths.get(FILE_PATH));
    }
}
