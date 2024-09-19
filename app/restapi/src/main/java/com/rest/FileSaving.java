package com.rest;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import com.core.User;
import com.core.Exercise;
import com.core.WorkoutSession;
import com.core.WorkoutSet;
import com.core.enums.*;

public class FileSaving {
    private String userFilePath;
    private String sessionFilePath;
    private String exerciseFilePath;
    private String setFilePath;

    private IdGenerator idGenerator = new IdGenerator();

    // Constructor to allow custom file paths
    public FileSaving(String userFilePath, String sessionFilePath, String exerciseFilePath, String setFilePath) {
        this.userFilePath = userFilePath;
        this.sessionFilePath = sessionFilePath;
        this.exerciseFilePath = exerciseFilePath;
        this.setFilePath = setFilePath;
    }

    // Default constructor (uses the default file paths)
    public FileSaving() {
        this.userFilePath = "users.csv";
        this.sessionFilePath = "workoutsessions.csv";
        this.exerciseFilePath = "workoutexercises.csv";
        this.setFilePath = "workoutsets.csv";
    }

    public void saveUser(User user) throws IOException {
        File setUserFile = new File(userFilePath);  // Use the instance variable, not the hardcoded path

        // Create the file if it doesn't exist
        if (!setUserFile.exists()) {
            setUserFile.createNewFile();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(userFilePath, true))) {
            writer.write(user.getUserId() + "," + user.getUsername() + "," + user.getPassword() + "," + user.getEmail() + "," + user.getFullName());
            writer.newLine();
        }
    }

    public void saveWorkoutSession(WorkoutSession session, int userId) throws IOException {
        File setSessionFile = new File(sessionFilePath);

        if (!setSessionFile.exists()) {
            setSessionFile.createNewFile();
        }

        List<String> existingSessions = loadSessionsForUser(userId);
        String sessionId = idGenerator.generateSessionId(userId, existingSessions.size()); // Generate sessionId

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String currentDate = LocalDate.now().format(formatter);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(sessionFilePath, true))) {
            writer.write(sessionId + "," + userId + "," + session.getName() + "," + session.getType() + "," + session.getIntensity() + "," + currentDate);
            writer.newLine();
        }
    }

    public void saveExercise(Exercise exercise, int sessionId) throws IOException {
        File setExerciseFile = new File(exerciseFilePath);
        if(!setExerciseFile.exists()) {
            setExerciseFile.createNewFile();
        }

        List<String> existingExercises = loadExercisesForSession(sessionId);
        String exerciseId = idGenerator.generateExerciseId(sessionId, existingExercises.size()); // Generate exerciseId
    
        // Save the exercise in the format: exerciseId,sessionId,exerciseName,purpose,mechanics,force
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(exerciseFilePath, true))) {
            writer.write(exerciseId + "," + sessionId + "," + exercise.getName() + "," 
                         + exercise.getPurpose() + "," + exercise.getMechanics() + "," 
                         + exercise.getForce());
            writer.newLine();
        }
    }

    public void saveWorkoutSet(WorkoutSet set, int exerciseId) throws IOException {
        File setSetFile = new File(setFilePath);
        if (!setSetFile.exists()) {
            setSetFile.createNewFile();
        }
        
        List<String> existingSets = loadWorkoutSetsForExercise(exerciseId);
        int setId = idGenerator.generateSetId(existingSets); // Generate setId

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(setFilePath, true))) {
            writer.write(setId + "," + exerciseId + "," + set.getExerciseName() + "," + set.getKilos() + "," + set.getReps());
            writer.newLine();
        }
    }

    public List<User> loadAllUsers() throws IOException {
        List<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(userFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                User user = new User(
                    parts[1],                    // username
                    parts[2],                    // password
                    parts[3],                    // email
                    parts[4]                     // full_name
                );
                users.add(user);
            }
        }
        return users;
    }

    // Load workout sessions for a user
    public List<String> loadSessionsForUser(int userId) throws IOException {
        List<String> loadedSessions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(sessionFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                
                // Only load sessions for the specific user
                if (Integer.parseInt(parts[1]) == userId) {  // Filter by user_id (parts[1])
                    String sessionId = parts[0];  // session_id (parts[0])
                    String sessionName = parts[2];  // session name (parts[2])
                    String sessionType = parts[3];  // session type (parts[3])
                    String sessionIntensity = parts[4];  // session intensity (parts[4])
                    String sessionDateTime = parts[5];  // session dateTime (parts[5])
    
                    // Format the loaded data like it was saved
                    String formattedSession = sessionId + "," + userId + "," + sessionName + "," + sessionType + "," + sessionIntensity + "," + sessionDateTime;
                    
                    // Add the formatted session string to the list
                    loadedSessions.add(formattedSession);
                }
            }
        }
        return loadedSessions;
    }
    

    // Load exercises for a session
    public List<String> loadExercisesForSession(int sessionId) throws IOException {
        List<String> exercisesWithIds = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(exerciseFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (Integer.parseInt(parts[1]) == sessionId) {  // Filter by session_id (parts[1])
                    // Extract all fields including exerciseId and sessionId
                    String exerciseId = parts[0];  // exercise_id from CSV (parts[0])
                    String exerciseName = parts[2];  // exercise_name from CSV (parts[2])
                    Purpose purpose = Purpose.valueOf(parts[3]);  // purpose from CSV (parts[3])
                    Mechanics mechanics = Mechanics.valueOf(parts[4]);  // mechanics from CSV (parts[4])
                    Force force = Force.valueOf(parts[5]);  // force from CSV (parts[5])

                    // Create a formatted string to include all data (exerciseId, sessionId, and core data)
                    String formattedExercise = exerciseId + "," + sessionId + "," + exerciseName + "," 
                                               + purpose + "," + mechanics + "," + force;

                    // Add the formatted string to the list
                    exercisesWithIds.add(formattedExercise);
                }
            }
        }
        return exercisesWithIds;
    }

    // Load workout sets for an exercise
    public List<String> loadWorkoutSetsForExercise(int exerciseId) throws IOException {
        List<String> workoutSetsWithIds = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(setFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (Integer.parseInt(parts[1]) == exerciseId) {  // Filter by exerciseId (parts[1])
                    int setId = Integer.parseInt(parts[0]);  // setId from CSV (parts[0])
                    String exerciseName = parts[2];          // exerciseName from CSV (parts[2])
                    int kilos = Integer.parseInt(parts[3]);  // kilos from CSV (parts[3])
                    int reps = Integer.parseInt(parts[4]);   // reps from CSV (parts[4])
    
                    // Create a formatted string to include all data (setId, exerciseId, and core data)
                    String formattedWorkoutSet = setId + "," + exerciseId + "," + exerciseName + "," 
                                                 + kilos + "," + reps;
    
                    // Add the formatted string to the list
                    workoutSetsWithIds.add(formattedWorkoutSet);
                }
            }
        }
        return workoutSetsWithIds;
    }
}
