package com.fxui;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.core.Exercise;
import com.core.User;
import com.core.UserManager;
import com.core.enums.Force;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.json.AppPersistence;

public class RemoteUserManagerAccessTest {

    @Mock
    private AppPersistence mockAppPersistence;

    @Mock
    private HttpClient mockHttpClient;

    @Mock
    private HttpResponse<String> mockHttpResponse;

    @Mock
    private UserManager mockUserManager;

    private ObjectMapper objectMapper;
    private RemoteUserManagerAccess remoteUserManagerAccess;
    private static final String BASE_URL = "http://localhost:8080";

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        
        // Configure ObjectMapper with JavaTimeModule
        objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
    
        when(mockAppPersistence.getObjectMapper()).thenReturn(objectMapper);
        remoteUserManagerAccess = new RemoteUserManagerAccess(mockAppPersistence, URI.create(BASE_URL));
        
        // Inject mocks
        try {
            var httpClientField = RemoteUserManagerAccess.class.getDeclaredField("httpClient");
            httpClientField.setAccessible(true);
            httpClientField.set(remoteUserManagerAccess, mockHttpClient);

            var userManagerField = RemoteUserManagerAccess.class.getDeclaredField("userManager");
            userManagerField.setAccessible(true);
            userManagerField.set(remoteUserManagerAccess, mockUserManager);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testCreateUser() throws Exception {
        User user = new User("testuser", "Password123!", "Test User", "test@example.com", new ArrayList<>());
        
        String userJson = """
            {
                "username": "testuser",
                "password": "Password123!",
                "email": "test@example.com",
                "fullName": "Test User",
                "workoutList": [],
                "exerciseDatabase": []
            }""";

        // Configure mocks
        when(mockHttpResponse.statusCode()).thenReturn(201);
        when(mockHttpResponse.body()).thenReturn(userJson);
        when(mockHttpClient.send(
            argThat(request -> 
                request.uri().toString().equals(BASE_URL + "/api/users")),
            any(HttpResponse.BodyHandler.class)
        )).thenReturn(mockHttpResponse);

        // Act
        User createdUser = remoteUserManagerAccess.createUser(user);

        // Assert
        assertNotNull(createdUser, "Created user should not be null");
        assertEquals(user.getUsername(), createdUser.getUsername());
        assertEquals(user.getEmail(), createdUser.getEmail());
        assertEquals(user.getFullName(), createdUser.getFullName());
    
    }

    @Test
    public void testCreateUser_Conflict() throws Exception {
        // Arrange
        User user = new User("existinguser", "password123", "test@example.com", "Test User", new ArrayList<>());
        
        when(mockHttpResponse.statusCode()).thenReturn(409); // Conflict
        when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
            .thenReturn(mockHttpResponse);

        // Act & Assert
        assertThrows(RuntimeException.class, () -> 
            remoteUserManagerAccess.createUser(user),
            "Should throw exception when user already exists");
    }

    @Test
    public void testGetUserManager() {
        // Arrange & Act
        UserManager result = remoteUserManagerAccess.getUserManager();

        // Assert
        assertNotNull(result, "UserManager should not be null");
        assertEquals(mockUserManager, result, "Should return the mocked UserManager");
    }

    @Test
    public void testGetUserByUsername_Success() throws Exception {
        // Arrange
        String username = "testuser";
        
        String userJson = """
            {
                "username": "testuser",
                "password": "Password123!",
                "email": "test@example.com",
                "fullName": "Test User",
                "workoutList": [],
                "exerciseDatabase": []
            }""";
        
        // Print the JSON we're using
        System.out.println("Test JSON: " + userJson);
        
        // Configure mocks with debugging
        when(mockHttpResponse.statusCode()).thenReturn(200);
        when(mockHttpResponse.body()).thenReturn(userJson);
        when(mockHttpClient.send(
            argThat(request -> {
                System.out.println("Request URI: " + request.uri());
                System.out.println("Request headers: " + request.headers());
                return request.uri().toString().equals(BASE_URL + "/api/users/" + username);
            }),
            any(HttpResponse.BodyHandler.class)
        )).thenReturn(mockHttpResponse);

        try {
            // Act
            User actualUser = remoteUserManagerAccess.getUserByUsername(username);
            
            // Assert
            assertNotNull(actualUser, "User should not be null");
            assertEquals("testuser", actualUser.getUsername());
            assertEquals("Test User", actualUser.getFullName());
            assertEquals("test@example.com", actualUser.getEmail());
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            System.out.println("Response status: " + mockHttpResponse.statusCode());
            System.out.println("Response body: " + mockHttpResponse.body());
            throw e;
        }
    }

    @Test
    public void testGetUserByUsername_UserNotFound() throws Exception {
        // Arrange
        String username = "nonexistentuser";
        when(mockHttpResponse.statusCode()).thenReturn(404);
        when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
            .thenReturn(mockHttpResponse);

        // Act & Assert
        assertThrows(RuntimeException.class, () -> 
            remoteUserManagerAccess.getUserByUsername(username));
    }

    @Test
    public void testCreateExerciseForUser() throws Exception {
        // Arrange
        String username = "testuser";
        Exercise exercise = new Exercise("Running", Purpose.STAMINA, Mechanics.COMPOUND, Force.STATIC);
        
        // Create JSON that matches EXACTLY what your server would return
        String exerciseJson = """
            {
                "exerciseName": "Running",
                "purpose": "STAMINA",
                "mechanics": "COMPOUND",
                "force": "STATIC"
            }""";

        // Configure mocks with specific URI verification
        when(mockHttpResponse.statusCode()).thenReturn(201);
        when(mockHttpResponse.body()).thenReturn(exerciseJson);
        when(mockHttpClient.send(
            argThat(request -> 
                request.uri().toString().equals(BASE_URL + "/api/users/" + username + "/exercises")),
            any(HttpResponse.BodyHandler.class)
        )).thenReturn(mockHttpResponse);

        // Act
        Exercise createdExercise = remoteUserManagerAccess.createExerciseForUser(username, exercise);

        // Assert
        assertNotNull(createdExercise, "Created exercise should not be null");
        assertEquals(exercise.getExerciseName(), createdExercise.getExerciseName());
        assertEquals(exercise.getPurpose(), createdExercise.getPurpose());
        assertEquals(exercise.getMechanics(), createdExercise.getMechanics());
        assertEquals(exercise.getForce(), createdExercise.getForce());
    }

    @Test
    public void testGetAllUsernames() throws Exception {
        // Arrange
        List<String> usernames = Arrays.asList("user1", "user2", "user3");
        String usernamesJson = objectMapper.writeValueAsString(usernames);

        // Configure mocks
        when(mockHttpClient.send(
            any(HttpRequest.class),
            any(HttpResponse.BodyHandler.class)
            )).thenReturn(mockHttpResponse);
        
        when(mockHttpResponse.statusCode()).thenReturn(200);
        when(mockHttpResponse.body()).thenReturn(usernamesJson);


        // Act
        List<String> result = remoteUserManagerAccess.getAllUsernames();

        // Assert
        assertNotNull(result, "Result should not be null");
        assertEquals(3, result.size(), "Should return correct number of usernames");
        assertEquals(usernames, result, "Should return the expected usernames");
    }

    @Test
    public void testCreateExerciseForUserUnexpectedStatusCode() throws Exception {
        String username = "testuser";
        Exercise exercise = new Exercise("Morning", Purpose.STAMINA,Mechanics.COMPOUND, Force.STATIC);

        // Configure mock response to return a non-201 status code
        when(mockHttpResponse.statusCode()).thenReturn(400);  // Bad Request, for example
        when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
            .thenReturn((HttpResponse<String>) mockHttpResponse);

        // Expect RuntimeException due to unexpected status code
        RuntimeException exception = assertThrows(RuntimeException.class, 
            () -> remoteUserManagerAccess.createExerciseForUser(username, exercise));
        assertEquals("Unexpected response code: 400", exception.getMessage());
    }

    @Test
    public void testDeleteUser() throws Exception {
        String username = "testuser";

        // Configure HttpResponse mock
        when(mockHttpResponse.statusCode()).thenReturn(204);

        // Configure HttpClient mock to return the mock HttpResponse
        when(mockHttpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
        .<String>thenReturn((HttpResponse<String>) mockHttpResponse);


        // Call the method under test
        remoteUserManagerAccess.deleteUser(username);

        // Verify the response
        // No exception should be thrown
    }
}