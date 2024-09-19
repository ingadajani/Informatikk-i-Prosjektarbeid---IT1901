package com.rest;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.Map.Entry;

import com.core.User;
import com.core.Exercise;
import com.core.WorkoutSession;
import com.core.WorkoutSet;
import com.core.enums.Intensity;
import com.core.enums.Type;

public class FileSaving {
    private static final String USER_FILE_PATH = "Users.csv";
    private static final String SESSION_FILE_PATH = "WorkoutSessions.csv";
    private static final String EXERCISE_FILE_PATH = "WorkoutExercises.csv";
    private static final String SET_FILE_PATH = "WorkoutSets.csv";

    private IdGenerator idGenerator = new IdGenerator();

    public void saveUser(User user) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE_PATH, true))) {
            writer.write(user.getUserId() + "," + user.getUsername() + "," + user.getFullName()+ "," + user.getPassword() + "," + user.getEmail());
            writer.newLine();
        }
    }

    public void saveWorkoutSession(WorkoutSession session, int userId) throws IOException {
        List<WorkoutSession> existingSessions = loadSessionsForUser(userId);
        int sessionId = idGenerator.generateSessionId(userId, existingSessions.size()); // Generate sessionId

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SESSION_FILE_PATH, true))) {
            writer.write(sessionId + "," + userId + "," + session.getName() + "," + session.getType() + "," + session.getIntensity() + "," + session.getDateTime());
            writer.newLine();
        }
    }

    public void saveExercise(Exercise exercise, int sessionId, int userId) throws IOException {
        List<Exercise> existingExercises = loadExercisesForSession(sessionId);
        int exerciseId = idGenerator.generateExerciseId(userId, existingExercises.size()); // Generate exerciseId

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(EXERCISE_FILE_PATH, true))) {
            writer.write(exerciseId + "," + sessionId + "," + exercise.getName());
            writer.newLine();
        }
    }

    public void saveWorkoutSet(WorkoutSet set, int exerciseId) throws IOException {
        List<WorkoutSet> existingSets = loadWorkoutSetsForExercise(exerciseId);
        int setId = idGenerator.generateSetId(existingSets); // Generate setId

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SET_FILE_PATH, true))) {
            writer.write(setId + "," + exerciseId + "," + set.getKilos() + "," + set.getReps());
            writer.newLine();
        }
    }

    public List<User> loadAllUsers() throws IOException {
        List<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                User user = new User(
                    Integer.parseInt(parts[0]),  // user_id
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
    public List<WorkoutSession> loadSessionsForUser(int userId) throws IOException {
        List<WorkoutSession> sessions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(SESSION_FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (Integer.parseInt(parts[1]) == userId) {  // Filter by user_id
                    WorkoutSession session = new WorkoutSession(
                        Integer.parseInt(parts[0]),  // session_id
                        Integer.parseInt(parts[1]),  // user_id
                        parts[2],                    // name
                        Type.valueOf(parts[3]),      // type
                        Intensity.valueOf(parts[4]), // intensity
                        LocalDateTime.parse(parts[5])// dateTime
                    );
                    sessions.add(session);
                }
            }
        }
        return sessions;
    }

    // Load exercises for a session
    public List<Exercise> loadExercisesForSession(int sessionId) throws IOException {
        List<Exercise> exercises = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(EXERCISE_FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (Integer.parseInt(parts[1]) == sessionId) {  // Filter by session_id
                    Exercise exercise = new Exercise(
                        Integer.parseInt(parts[0]),  // exercise_id
                        parts[2]                     // exercise_name
                    );
                    exercises.add(exercise);
                }
            }
        }
        return exercises;
    }

    // Load workout sets for an exercise
    public List<WorkoutSet> loadWorkoutSetsForExercise(int exerciseId) throws IOException {
        List<WorkoutSet> sets = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(SET_FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (Integer.parseInt(parts[1]) == exerciseId) {  // Filter by exercise_id
                    WorkoutSet set = new WorkoutSet(
                        Integer.parseInt(parts[0]),  // set_id
                        Integer.parseInt(parts[2]),  // kilosLifted
                        Integer.parseInt(parts[3])   // reps
                    );
                    sets.add(set);
                }
            }
        }
        return sets;
    }
}
