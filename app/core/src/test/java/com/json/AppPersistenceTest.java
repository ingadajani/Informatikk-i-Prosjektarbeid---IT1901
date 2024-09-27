package com.json;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.core.ExerciseList;
import com.core.User;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;
import com.core.WorkoutSet;
import com.core.enums.Intensity;
import com.core.enums.Type;

public class AppPersistenceTest {
    
    private static AppPersistence persistence;

    @BeforeAll
    public static void setUp() {
        persistence = new AppPersistence();

        // SETTING UP TEST DATA FOR FILE:

        UserManager userManager = new UserManager();
        User user1 = new User("chripaul", "Voff123!", "christoffer p", "chris@gmail.com");
        ExerciseList list = new ExerciseList();
        user1.setExercises(list);

        WorkoutSession session1 = new WorkoutSession("Early Morning Workout", Type.STRENGTH, Intensity.HIGH);
        WorkoutSet workoutSet = new WorkoutSet(100, 10);
        WorkoutSet workoutSet2 = new WorkoutSet(90, 8);
        WorkoutSessionExercise exercise1 = new WorkoutSessionExercise("Benchpress");
        exercise1.addWorkoutSet(workoutSet);
        exercise1.addWorkoutSet(workoutSet2);

        WorkoutSession session2 = new WorkoutSession("Late Workout", Type.STRENGTH, Intensity.HIGH);
        WorkoutSet workoutSet3 = new WorkoutSet(100, 5);
        WorkoutSessionExercise exercise2 = new WorkoutSessionExercise("Incline Benchpress");
        exercise2.addWorkoutSet(workoutSet3);

        session2.addExerciseToWorkout(exercise2);
        session1.addExerciseToWorkout(exercise1);

        user1.addSession(session1);
        user1.addSession(session2);

        User user2 = new User("tester", "test123!", "Test mcTest", "test@gmail.com");

        try {
            userManager.addUser(user1);
            userManager.addUser(user2);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testFilePath() {
        //Has to set the file to a json file
        persistence.setSaveFile("usermanager.json");
        Path filePath = persistence.getFilePath();

        // name of file should be "usermanager.json"

        File file = filePath.toFile();

        assertEquals("usermanager.json", file.getName());

        // Path to file should be "user.home"

        assertEquals("user.home", filePath);

    }

    @Test
    public void testSave() {

    }

    @Test
    public void testLoad() {

    }
}
