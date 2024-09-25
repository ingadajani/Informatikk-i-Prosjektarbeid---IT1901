package com.json;

import org.junit.Test;
import org.junit.jupiter.api.BeforeAll;

import com.core.Exercise;
import com.core.ExerciseList;
import com.core.User;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.core.enums.Force;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;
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
    void testSerializers() {
        UserManager userManager = UserManager.getUserManager();
        User user1 = new User();
        user1.setUserID(0);
        user1.setUsername("chripaul");
        user1.setPassword("Mjau123!");
        user1.setEMail("ch@gmail.com");
        user1.setFullName("chri paul");

        // Creating a user exercise database
        ExerciseList exerciseDatabase = new ExerciseList();
        Exercise exercise1 = new Exercise("Benchpress", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH);
        exerciseDatabase.addExercise(exercise1);

        // adding database to user

        user1.setExercises(exerciseDatabase);

        // Adding a workoutsession for user

        
    }
}
