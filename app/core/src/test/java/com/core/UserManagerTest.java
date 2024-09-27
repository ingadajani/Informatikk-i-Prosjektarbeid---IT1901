package com.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class UserManagerTest {

    private static UserManager userManager;
    private static User testingUser;

    @BeforeAll
    public static void setUp() {
        userManager = new UserManager();
        testingUser = new User("test", "Test123!", null, null);
    }

    @Test
    public void testUser() {
        User user = new User();
        try {
            userManager.addUser(user);
        } catch (IllegalArgumentException | IOException e) {
            e.printStackTrace();
        }

        // After adding a user, the userList of userManager should have a size of 1.

        assertEquals(1, userManager.getUsers().size());

        user.setUsername("test");

        // Adding another user with the same username should throw an error, because usernames should be unique

        assertThrows(IllegalArgumentException.class, () -> userManager.addUser(new User("test", null, null, null)));

        // Now testing to remove a user:

        userManager.removeUser(user);

        assertEquals(0, userManager.getUsers().size());

        // Testing user verification:

        User testUser = new User("test1", "Test123!", null, null);

        try {
            userManager.addUser(testUser);
        } catch (IllegalArgumentException | IOException e) {
            e.printStackTrace();
        }

        // Attempting to login with wrong password gives false

        assertFalse(userManager.validateUser("test1", "Test"));

        // Attempting to login with wrong username gives false

        assertFalse(userManager.validateUser("test", "Test123!"));

        // Correctly entering both username and password gives true:

        assertTrue(userManager.validateUser("test1", "Test123!"));

    }

    @Test
    public void ExerciseDatabase() {

        // Each user automatically gets a database that is empty

        assertEquals(0, testingUser.getExercises().size());

        // When adding an exercise to the database it should grow

        testingUser.addExercise(new Exercise("test", null, null, null));

        assertEquals(1, testingUser.getExercises().size());

        // Attempting to add an existing exercise throws an error, they are compared by name

        assertThrows(IllegalArgumentException.class, () -> testingUser.addExercise(new Exercise("test", null, null, null)));
    }

    @Test
    public void WorkoutSessionForUser() {

    }

    @Test
    public void addWorkoutExerciseToSession() {

    }

    @Test
    public void addWorkoutSetToExercise() {

    }

}