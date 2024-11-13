package com.restserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.clearInvocations;
import static org.mockito.Mockito.when;

import com.core.User;
import com.core.UserManager;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.io.ClassPathResource;
import org.springframework.test.context.ActiveProfiles;

/**
 * Spring boot testing of user service.
 */
@SpringBootTest(classes = RestserverApplication.class)
@ActiveProfiles("test")
public class UserServiceIntegrationTest {

  @MockBean
  private UserManager userManager;

  @Autowired
  private UserService userService;

  /**
   * Set up test environment.
   */
  @BeforeEach
  public void setUp() {

    ClassPathResource resource = new ClassPathResource("restserver-users-test.json");

    try {
      userService.getAppPersistence().setTestFile(Paths.get(resource.getURI()));
    } catch (IOException e) {
      e.printStackTrace();
    }

    clearInvocations(userManager);
    List<User> testUsers = new ArrayList<>();
    when(userManager.getUsers()).thenReturn(testUsers);

    // Creating a mock user for the test case
    User testUser = new User("Testing", "Password123!", "Test User", "test@example.com",
        userManager.getExerciseDatabase());
    testUsers.add(testUser);
  }

  @Test
  public void testFindUserByUsernameFailure() {
    assertThrows(NoSuchElementException.class, 
        () -> userService.getUserByUsername("NonExistentUser"));
  }

  @Test
  public void testCreateUserSuccess() {
    User newUser = new User("SuccessUser", "BraBra111!", "Per Arne", "success@success.com",
        userManager.getExerciseDatabase());

    // When the user is created, the mock should not throw any exception

    User createdUser = userService.createUser(newUser);
    assertNotNull(createdUser);
    assertEquals("SuccessUser", createdUser.getUsername());
    assertEquals("success@success.com", createdUser.getEmail());
  }

  // @Test
  // public void testCreateUser_UserExists() {
  // User existingUser = userService.getUserByUsername("Testing");
  // if (existingUser != null) {
  // System.out.println("User 'Testing' exists as expected before test case.");
  // } else {
  // System.out.println("User 'Testing' was not found in setup. Test setup may not
  // be correct.");
  // }
  // IllegalArgumentException exception =
  // assertThrows(IllegalArgumentException.class, () -> {
  // userService.createUser(new User("Testing", "Password123!", "Test User",
  // "test@example.com", userManager.getExerciseDatabase()));
  // });
  // assertEquals("A user with that name already exists!",
  // exception.getMessage());
  // }
}
