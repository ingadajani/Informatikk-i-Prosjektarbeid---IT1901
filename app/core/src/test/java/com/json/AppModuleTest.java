package com.json;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.core.Exercise;
import com.core.User;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;
import com.core.WorkoutSet;
import com.core.enums.Force;
import com.core.enums.Intensity;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;
import com.core.enums.Type;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.json.internal.AppModule;

public class AppModuleTest {
    
    private static ObjectMapper mapper;

    @BeforeAll
    public static void setUp() {
        mapper = new ObjectMapper();
        mapper.registerModule(new AppModule());
    }

    @Test
    public void testSerializers() {
        UserManager userManager = new UserManager();
        User user1 = new User();
        user1.setUsername("chripaul");
        user1.setPassword("Mjau123!");
        user1.setEMail("ch@gmail.com");
        user1.setFullName("chri paul");

        // Creating a user exercise database
        List<Exercise> exerciseDatabase = new ArrayList<>();
        Exercise exercise1 = new Exercise("Benchpress", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH);
        exerciseDatabase.add(exercise1);

        // adding database to user

        user1.setExercises(exerciseDatabase);

        // Adding a workoutsession for user

        WorkoutSession session1 = new WorkoutSession("Early Morning Workout", Type.STRENGTH, Intensity.HIGH);
        WorkoutSet workoutSet = new WorkoutSet(100, 10);
        WorkoutSet workoutSet2 = new WorkoutSet(90, 8);
        WorkoutSessionExercise exercise = new WorkoutSessionExercise("Benchpress", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH);
        exercise.addWorkoutSet(workoutSet);
        exercise.addWorkoutSet(workoutSet2);
        
        user1.addSession(session1);
        
        //Testing to see if saved data is correct:
        
        try {
            assertEquals("{\"setNumber\":1,\"kilosLifted\":100,\"reps\":10}", mapper.writeValueAsString(workoutSet)); //Testing workoutSerializer
            assertEquals("{\"setNumber\":1,\"kilosLifted\":90,\"reps\":8}", mapper.writeValueAsString(workoutSet2)); //Testing workoutSerializer
        } catch (JsonProcessingException e) {
            fail();
        }

        // Testing workoutSession formatting:
        // Remove workoutSets to make string shorter
        
        session1.addExerciseToWorkout(exercise);
        exercise.removeWorkoutSet(workoutSet);
        exercise.removeWorkoutSet(workoutSet2);

        /*
         * Pretty Print Format of Workout Session:
         * 
         * {
         *   "name": "workoutName"
         *   "type": Type.STRENGTH
         *   "intensity": Intensity.HIGH
         *   "exerciseList": [
         *          {
         *             "name": "Benchpress"
         *             "workoutSets": [.....]
         *          }
         *      ]
         * }
         */

        try {
            assertEquals("{\"name\":\"Early Morning Workout\",\"type\":\"STRENGTH\",\"intensity\":\"HIGH\",\"exerciseList\":[{\"name\":\"Benchpress\",\"purpose\":\"CHEST\",\"mechanics\":\"COMPOUND\",\"force\":\"PUSH\",\"workoutSets\":[]}]}", mapper.writeValueAsString(session1));
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }


    }
}
