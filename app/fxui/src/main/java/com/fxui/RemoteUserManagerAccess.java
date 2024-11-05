package com.fxui;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import com.core.Exercise;
import com.core.User;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.json.AppPersistence;

/**
 * Remote UserManager access for communicating with a server.
 */
public class RemoteUserManagerAccess implements UserManagerAccess {

    private final URI endpointBaseUri;
    private final HttpClient httpClient;

    private ObjectMapper objectMapper;
    private AppPersistence appPersistence;

    private UserManager userManager;
    private String username;
    private WorkoutSession currentWorkoutSession;

    public RemoteUserManagerAccess(AppPersistence appPersistence) {
        this.endpointBaseUri = URI.create("http://localhost:8080/");
        this.httpClient = HttpClient.newBuilder().build();
        setAppPersistence(appPersistence);
    }

    public RemoteUserManagerAccess(AppPersistence appPersistence, URI endpointBaseUri) {
        this.endpointBaseUri = endpointBaseUri;
        this.httpClient = HttpClient.newBuilder().build();
        setAppPersistence(appPersistence);
    }

    /**
     * Retrieves UserManager from the remote server if not already cached.
     *
     * @return the UserManager instance.
     * @throws RuntimeException if there is an error during the HTTP request or
     * if the response cannot be parsed.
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
     * Fetches all usernames from the remote server.
     *
     * @return the List<String> instance.
     * @throws RuntimeException if there is a failure during the HTTP request or
     * parsing of the response.
     */
    public List<String> getAllUsernames() {
        HttpRequest request = HttpRequest.newBuilder(endpointBaseUri.resolve("/api/users")).GET()
                .header("Accept", "application/json").build();
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return objectMapper.readValue(response.body(), new TypeReference<List<String>>() {
            });
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to fetch usernames from server", e);
        }
    }

    /**
     * Retrieves user by username from the remote server.
     *
     * @param username the username of the user that will be retrieved
     * @return the User instance.
     * @throws RuntimeException if the user is not found or if there is a
     * failure during the HTTP request or response parsing.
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
     *
     * @throws RuntimeException if there is an error during the HTTP request or
     * if the server returns an unexpected status code.
     */
    public void setUserManager(UserManager userManager) {
        if (userManager != null) {
            try {
                String json = objectMapper.writeValueAsString(userManager);
                HttpRequest request = HttpRequest.newBuilder(endpointBaseUri.resolve("/usermanager"))
                        .header("Content-Type", "application/json").PUT(HttpRequest.BodyPublishers.ofString(json)).build();
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException("Failed to save UserManager to server", e);
            }
        }
    }

    /**
     * Creates and saves the User to the remote server.
     *
     * @param user the user object that is going to be created on the server.
     * @return the User instance.
     * @throws RuntimeException if there is a failure during the HTTP request or
     * if the response cannot be parsed.
     */
    public User createUser(User user) {
        try {
            String json = objectMapper.writeValueAsString(user);
            HttpRequest request = HttpRequest.newBuilder(endpointBaseUri.resolve("/api/users"))
                    .header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(json)).build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            userManager.addUser(user);
            autoSaveUserManager();
            return objectMapper.readValue(response.body(), User.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to create user on server", e);
        }
    }

    /**
     * Creates and saves Exercise for User on remote server .
     *
     * @param username of the user to create exercise for
     * @param exercise created for user
     * @return the Exercise instance.
     * @throws RuntimeException if the server responds with an unexpected status
     * code or if there is a failure during the HTTP request.
     */
    public Exercise createExerciseForUser(String username, Exercise exercise) {
        try {
            String json = objectMapper.writeValueAsString(exercise);
            HttpRequest request = HttpRequest.newBuilder(endpointBaseUri.resolve("/api/users/" + username + "/exercises"))
                    .header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(json)).build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 201) {
                throw new RuntimeException("Unexpected response code: " + response.statusCode());
            }

            return objectMapper.readValue(response.body(), Exercise.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to create exercise for user on server", e);
        }
    }

    /**
     * Deletes User from server.
     *
     * @param username the username of the user to delete.
     * @throws RuntimeException if there is an error when deleting the user or
     * server response is not as expected
     */
    public void deleteUser(String username) {
        HttpRequest request = HttpRequest.newBuilder(endpointBaseUri.resolve("/api/users/" + username)).DELETE().build();
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 204) {
                throw new RuntimeException("Failed to delete user from server, status code: " + response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to delete user from server", e);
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
        if (appPersistence != null) {
            try {
                appPersistence.saveUserManager(userManager);
                setUserManager(userManager);
            } catch (IllegalStateException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public AppPersistence getAppPersistence() {
        return appPersistence;
    }

    public void setAppPersistence(AppPersistence appPersistence) {
        this.appPersistence = appPersistence;
        this.objectMapper = appPersistence.getObjectMapper();
    }

}
