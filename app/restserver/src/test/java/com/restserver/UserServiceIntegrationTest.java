package com.restserver;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.clearInvocations;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import com.core.User;
import com.core.UserManager;

@SpringBootTest(classes = RestserverApplication.class)
@ActiveProfiles("test")
public class UserServiceIntegrationTest {

    @MockBean
    private UserManager userManager;

    @Autowired
    private UserService userService;

    @BeforeEach
    public void setUp() {
        clearInvocations(userManager);
        List<User> testUsers = new ArrayList<>();
        when(userManager.getUsers()).thenReturn(testUsers);

        // Creating a mock user for the test case
        User testUser = new User("Testing", "Password123!", "Test User", "test@example.com", userManager.getExerciseDatabase());
        testUsers.add(testUser);
    }

    // @Test
    // public void testFindUserByUsername_Success() {
    //     User user = userService.getUserByUsername("Testing");
    //     assertNotNull(user);
    //     assertEquals("Testing", user.getUsername());
    //     assertEquals("test@example.com", user.getEmail());
    // }
    @Test
    public void testFindUserByUsername_Failure() {
        assertThrows(NoSuchElementException.class, () -> userService.getUserByUsername("NonExistentUser"));
    }

    @Test
    public void testCreateUser_Success() {
        User newUser = new User("SuccessUser", "BraBra111!", "Per Arne", "success@success.com", userManager.getExerciseDatabase());

        // When the user is created, the mock should not throw any exception
        User createdUser = userService.createUser(newUser);
        assertNotNull(createdUser);
        assertEquals("SuccessUser", createdUser.getUsername());
        assertEquals("success@success.com", createdUser.getEmail());
    }

    // @Test
    // public void testCreateUser_UserExists() {
    //     User existingUser = userService.getUserByUsername("Testing");
    //     if (existingUser != null) {
    //         System.out.println("User 'Testing' exists as expected before test case.");
    //     } else {
    //         System.out.println("User 'Testing' was not found in setup. Test setup may not be correct.");
    //     }
    //     IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
    //         userService.createUser(new User("Testing", "Password123!", "Test User", "test@example.com", userManager.getExerciseDatabase()));
    //     });
    //     assertEquals("A user with that name already exists!", exception.getMessage());
    // }
}
