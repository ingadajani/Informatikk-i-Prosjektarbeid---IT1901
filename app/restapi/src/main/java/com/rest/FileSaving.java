package com.rest;

import java.io.*;
import java.util.*;

import com.gruppe25.Bruker;
import com.gruppe25.Exercise;
import com.gruppe25.WorkoutSession;
import com.gruppe25.WorkoutSet;

import java.time.LocalDateTime;

public class FileSaving implements FileSavingAPI {
    private Map<String, Bruker> userMap = new HashMap<>();
    String fileName = "workouts.csv";
    @Override
    public void saveAllUsers(String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Bruker user : userMap.values()) {
                writer.write(user.getUsername() + ":\n");
                for (WorkoutSession session : user.getSessions()) {
                    writer.write(session.getId() + "," + session.getType() + "," + session.getIntensity() + "\n");
                    for (Exercise exercise : session.getExercises()) {
                        writer.write(exercise.toString() + "\n");
                    }
                }
            }
        }
    }

    @Override
    public void loadAllUsers(String fileName) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            Bruker currentUser = null;

            while ((line = reader.readLine()) != null) {
                if (line.endsWith(":")) {
                    String username = line.replace(":", "").trim();
                    currentUser = new User(username, ""); // Password management could be added
                    userMap.put(username, currentUser);
                } else if (currentUser != null && line.contains(",")) {
                    String[] parts = line.split(",");
                    if (parts.length == 3) {
                        WorkoutSession session = new WorkoutSession(parts[1], parts[2]);
                        session.getId(); // Assume session ID is first part
                        currentUser.addSession(session);
                    } else {
                        // Load Exercise
                        Exercise exercise = new Exercise(parts[0], parts[1], parts[2], parts[3], Integer.parseInt(parts[4]), Integer.parseInt(parts[5]));
                        currentUser.getSessions().get(currentUser.getSessions().size() - 1).addExercise(exercise);
                    }
                }
            }
        }
    }

    @Override
    public void saveUser(Bruker bruker, String fileName) throws IOException {
        saveAllUsers(fileName); // For simplicity, save all users again
    }

    @Override
    public void loadUser(String username, String fileName) throws IOException {
        loadAllUsers(fileName); // For simplicity, load all users
    }

    @Override
    public void saveUser(Bruker bruker, String fileName) throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveUser'");
    }
}