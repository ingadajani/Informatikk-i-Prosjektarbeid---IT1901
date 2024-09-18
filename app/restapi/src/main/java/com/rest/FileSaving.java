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

public class FileSaving {
    private static final String USER_FILE_PATH = "Users.csv";
    private static final String SESSION_FILE_PATH = "WorkoutSessions.csv";
    private static final String EXERCISE_FILE_PATH = "WorkoutExercises.csv";
    private static final String SET_FILE_PATH = "WorkoutSets.csv";

    // Save User
    public void saveUser(User user) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE_PATH, true))) {
            writer.write(user.getUserId() + "," + user.getUsername() + "," + user.getPassword() + "," + user.getEmail() + "," + user.getFullName());
            writer.newLine();
        }
    }

    // Save WorkoutSession
    public void saveWorkoutSession(WorkoutSession session) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SESSION_FILE_PATH, true))) {
            writer.write(session.getSessionId() + "," + session.getUserId() + "," + session.getName() + "," + session.getType() + "," + session.getIntensity() + "," + session.getDateTime());
            writer.newLine();
        }
    }

    // Save Exercise
    public void saveExercise(Exercise exercise, int sessionId) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(EXERCISE_FILE_PATH, true))) {
            writer.write(exercise.getExerciseId() + "," + sessionId + "," + exercise.getName());
            writer.newLine();
        }
    }

    // Save WorkoutSet
    public void saveWorkoutSet(WorkoutSet set, int exerciseId) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SET_FILE_PATH, true))) {
            writer.write(set.getSetId() + "," + exerciseId + "," + set.getKilosLifted() + "," + set.getReps());
            writer.newLine();
        }
    }

    // Similarly, add methods to load users, sessions, exercises, and sets
}
