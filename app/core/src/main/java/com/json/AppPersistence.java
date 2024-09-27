package com.json;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.core.ExerciseList;
import com.core.User;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;
import com.core.WorkoutSet;
import com.core.enums.Intensity;
import com.core.enums.Type;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.json.internal.AppModule;

public class AppPersistence {

    private ObjectMapper mapper;

    public AppPersistence() {
        mapper = new ObjectMapper();
        mapper.registerModule(new AppModule());
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    private Path filePath = null;

    public void setSaveFile(String saveFile) {
        this.filePath = Paths.get(System.getProperty("user.home"), saveFile);
    }

    public Path getFilePath() {
        return filePath;
    }

    public UserManager loadUserManager() throws IOException, IllegalStateException {
        if (filePath == null) {
            throw new IllegalStateException("No file path has been set yet");
        }
        try (Reader reader = new FileReader(filePath.toFile(), StandardCharsets.UTF_8)) {
            return mapper.readValue(reader, UserManager.class);
        }
    }

    public void saveUserManager(UserManager userManager) throws IOException, IllegalStateException {
        if (filePath == null) {
            throw new IllegalStateException("No file path has been set yet");
        }
        try (Writer writer = new FileWriter(filePath.toFile(), StandardCharsets.UTF_8)) {
            mapper.writeValue(writer, userManager);
        }
    }

    public static void main(String[] args) {
        AppPersistence appPersistence = new AppPersistence();
        UserManager userManager = new UserManager();
        User user1 = new User("chripaul", "Voff123!", "christoffer p", "chris@gmail.com");
        ExerciseList list = new ExerciseList(1);
        user1.setExercises(list);

        WorkoutSession session1 = new WorkoutSession("Early Morning Workout", Type.STRENGTH, Intensity.HIGH);
        WorkoutSet workoutSet = new WorkoutSet(100, 10);
        WorkoutSet workoutSet2 = new WorkoutSet(90, 8);
        WorkoutSessionExercise exercise1 = new WorkoutSessionExercise(list.getExercises().get(1).getName());
        exercise1.addWorkoutSet(workoutSet);
        exercise1.addWorkoutSet(workoutSet2);

        WorkoutSession session2 = new WorkoutSession("Late Workout", Type.STRENGTH, Intensity.HIGH);
        WorkoutSet workoutSet3 = new WorkoutSet(100, 5);
        WorkoutSessionExercise exercise2 = new WorkoutSessionExercise(list.getExercises().get(0).getName());
        exercise2.addWorkoutSet(workoutSet3);

        session2.addExerciseToWorkout(exercise2);
        session1.addExerciseToWorkout(exercise1);

        user1.addSession(session1);
        user1.addSession(session2);

        User user2 = new User("chri", "Voff3!", "chrifer p", "chris@gmail.com");

        try {
            userManager.addUser(user1);
            userManager.addUser(user2);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            appPersistence.setSaveFile("userManager.json");
            appPersistence.saveUserManager(userManager);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
