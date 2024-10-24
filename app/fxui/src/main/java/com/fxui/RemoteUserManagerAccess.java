package com.fxui;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import com.core.User;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.json.AppPersistence;


/**
 * Remote UserManager access for communicating with a server.
 */
public class RemoteUserManagerAccess {

    private final URI endpointBaseUri;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    private UserManager userManager;
    private String username;
    private WorkoutSession currentWorkoutSession;


    public RemoteUserManagerAccess(URI endpointBaseUri) {
        this.endpointBaseUri = endpointBaseUri;
        this.httpClient = HttpClient.newBuilder().build();
        AppPersistence appPersistence = new AppPersistence();
        this.objectMapper = appPersistence.getObjectMapper(); // Get ObjectMapper from AppPersistence
    }

    /**
     * Retrieves UserManager from the remote server if not already cached.
     *
     * @return the UserManager instance.
     */
    public UserManager getUserManager() {
        if (userManager == null) {
            HttpRequest request = HttpRequest.newBuilder(endpointBaseUri.resolve("/usermanager")).GET()
                    .header("Accept", "application/json").build();
            try {
                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
                userManager = objectMapper.readValue(response.body(), UserManager.class);
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException("Failed to fetch UserManager from server", e);
            }
        }
        return userManager;
    }

    /**
     * Retrieves all usernames from the remote server.
     *
     * @return the List<String> instance.
     */

    public List<String> getAllUsernames() {
        HttpRequest request = HttpRequest.newBuilder(endpointBaseUri.resolve("/api/users")).GET()
                .header("Accept", "application/json").build();
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return objectMapper.readValue(response.body(), new TypeReference<List<String>>() {});
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to fetch usernames from server", e);
        }
    }

    /**
     * Retrieves user by username from the remote server.
     *
     * @return the User instance.
     */
    public User getUserByUsername(String username) {
        HttpRequest request = HttpRequest.newBuilder(endpointBaseUri.resolve("/api/users/" + username)).GET()
                .header("Accept", "application/json").build();
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return objectMapper.readValue(response.body(), User.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to fetch user from server", e);
        }
    }


    /**
     * Saves the UserManager to the remote server.
     */
    public void setUserManager() {
        if (userManager != null) {
            try {
                String json = objectMapper.writeValueAsString(userManager);
                HttpRequest request = HttpRequest.newBuilder(endpointBaseUri.resolve("/usermanager"))
                        .header("Content-Type", "application/json").PUT(HttpRequest.BodyPublishers.ofString(json))
                        .build();
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException("Failed to save UserManager to server", e);
            }
        }
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public WorkoutSession getCurrentWorkoutSession() {
        return currentWorkoutSession;
    }

    public void setCurrentWorkoutSession(WorkoutSession workoutSession) {
        this.currentWorkoutSession = workoutSession;
    }

    public void autoSaveUserManager() {
        setUserManager();
    }

}
