package com.rest;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.Map.Entry;

import com.core.Bruker;
import com.core.Exercise;
import com.core.WorkoutSession;
import com.core.WorkoutSet;

public class FileSaving implements FileSavingAPI {
    private static final String FILE_PATH = "workouts.csv";

    @Override
    public void saveToFile(Bruker bruker) throws IOException {
        // Check if file exists
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            file.createNewFile();
        }

        // Load existing data and keep track of users
        Map<String, List<String>> existingData = loadExistingData();

        // Prepare data for the current user
        List<String> sessionData = new ArrayList<>();
        for (WorkoutSession session : bruker.getSessions().values()) {
            StringBuilder sessionBuilder = new StringBuilder();
            sessionBuilder.append(session.getName()).append(",");
            sessionBuilder.append(session.getType()).append(",");
            sessionBuilder.append(session.getIntensity()).append(",");
            sessionBuilder.append(LocalDateTime.now()).append(","); // session ID
            // Append details about each workout set
            for (Entry<Exercise, ArrayList<WorkoutSet>> entry : session.getWorkoutSession().entrySet()) {
                Exercise ex = entry.getKey();
                for (WorkoutSet set : entry.getValue()) {
                    sessionBuilder.append(ex.getName()).append(",")
                                  .append(set.getKilos()).append(",")
                                  .append(set.getReps()).append(",");
                }
            }
            sessionData.add(sessionBuilder.toString());
        }

        // Add or update user data
        existingData.put(bruker.getUsername(), sessionData);

        // Write data back to the CSV file
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(FILE_PATH))) {
            for (Map.Entry<String, List<String>> entry : existingData.entrySet()) {
                for (String session : entry.getValue()) {
                    writer.write(entry.getKey() + "," + session);
                    writer.newLine();
                }
            }
        }
    }

    public void loadFromFile() throws IOException {
        // TODO (if needed) Method for loading data from the file
        throw new UnsupportedOperationException("Unimplemented method 'loadFromFile'");
    }

    public Map<String, List<String>> loadExistingData() throws IOException {
        Map<String, List<String>> data = new HashMap<>();
        File file = new File(FILE_PATH);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    String username = parts[0];
                    data.putIfAbsent(username, new ArrayList<>());
                    data.get(username).add(String.join(",", Arrays.copyOfRange(parts, 1, parts.length)));
                }
            }
        }
        return data;
    }


}
