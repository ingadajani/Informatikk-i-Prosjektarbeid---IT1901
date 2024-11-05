package com.fxui;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.core.User;
import com.core.UserManager;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.json.AppPersistence;

import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;

public class RemoteUserManagerAccessIntegrationTest {

    private MockWebServer mockWebServer;
    private RemoteUserManagerAccess remoteUserManagerAccess;
    private ObjectMapper objectMapper;
    private UserManager mockUserManager;

    @BeforeEach
    public void setUp() throws IOException {
        mockWebServer = new MockWebServer();
        mockWebServer.start(8081);

        // Set up AppPersistence and ObjectMapper
        AppPersistence appPersistence = new AppPersistence();
        objectMapper = appPersistence.getObjectMapper();
        // Initialize RemoteUserManagerAccess with the mock server URL
        URI testUri = mockWebServer.url("/").uri();
        remoteUserManagerAccess = new RemoteUserManagerAccess(appPersistence, testUri);

        mockUserManager = new UserManager(); // Use the class-level variable
        remoteUserManagerAccess.setUserManager(mockUserManager);
    }

    @AfterEach
    public void tearDown() throws IOException {
        mockWebServer.shutdown();
    }

    @Test
    public void testGetUserByUsername() throws Exception {
        User mockUser = new User("testuser", "Passord!123", "Test User", "test@example.com", new ArrayList<>());
        String mockUserJson = objectMapper.writeValueAsString(mockUser);

        // Enqueue a mock response with a timeout
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody(mockUserJson)
                .addHeader("Content-Type", "application/json")
                .setBodyDelay(1, TimeUnit.SECONDS)); // Add a delay to simulate network latency

        // Call the method and verify
        User fetchedUser = remoteUserManagerAccess.getUserByUsername("testuser");
        assertNotNull(fetchedUser);
        assertEquals("testuser", fetchedUser.getUsername());
    }

    @Test
    public void testCreateUser() throws Exception {
        User newUser = new User("newuser", "newpassword123!", "New User", "new@example.com", new ArrayList<>());
        String newUserJson = objectMapper.writeValueAsString(newUser);

        // Enqueue a mock response for user creation with a timeout
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(201)
                .setBody(newUserJson)
                .addHeader("Content-Type", "application/json")
                .setBodyDelay(1, TimeUnit.SECONDS)); // Add a delay to simulate network latency

        // Call the createUser method and verify
        User createdUser = remoteUserManagerAccess.createUser(newUser);
        assertNotNull(createdUser);
        assertEquals("newuser", createdUser.getUsername());
    }

    @Test
    public void testGetUserManager() throws Exception {
        // Initialize mockUserManager with a user
        mockUserManager.addUser(new User("testuser", "Password123!", "Test User", "test@example.com", new ArrayList<>()));

        // Serialize the mock UserManager to JSON
        String jsonResponse = objectMapper.writeValueAsString(mockUserManager);

        // Enqueue a mock response for the getUserManager() request with a timeout
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody(jsonResponse)
                .addHeader("Content-Type", "application/json")
                .setBodyDelay(1, TimeUnit.SECONDS)); // Add a delay to simulate network latency

        // Call the getUserManager method
        UserManager userManager = remoteUserManagerAccess.getUserManager();

        // Verify the UserManager is not null and contains the expected user
        assertNotNull(userManager, "UserManager should not be null");
        assertEquals(1, userManager.getUsers().size(), "UserManager should contain one user");
        assertEquals("testuser", userManager.getUsers().get(0).getUsername(), "Username should match the mock data");
    }

}
