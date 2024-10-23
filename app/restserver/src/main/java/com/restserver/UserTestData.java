package com.restserver;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import com.core.User;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;
import com.core.enums.Force;
import com.core.enums.Intensity;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;
import com.core.enums.Type;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.json.internal.AppModule;

public class UserTestData {

  ObjectMapper objectMapper = new ObjectMapper();

  UserManager userManager = new UserManager();
  User user = userManager.createNewUser("Test", "Test123!", "Test Testing", "Test@testmail.com");
  WorkoutSession session = new WorkoutSession("Workout", Type.STRENGTH, Intensity.HIGH, LocalDateTime.now());

  String json;
  String jsonWorkout;


  public UserTestData() {
    generateStringData();
  }


  private void generateStringData() {
    objectMapper.registerModule(new AppModule());
    objectMapper.registerModule(new JavaTimeModule());

    try {
      json = objectMapper.writeValueAsString(user);
      jsonWorkout = objectMapper.writeValueAsString(session);
    } catch (JsonProcessingException e) {
      e.printStackTrace();
    }
  }

  public void sendPostRequest() {
    HttpClient client = HttpClient.newHttpClient();
    HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:8080/api/users")) // Change to your
                                                                                                      // actual endpoint
        .header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(json)).build();

    try {
      HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
      // Print response details
      System.out.println("Response status code: " + response.statusCode());
      System.out.println("Response body: " + response.body());
      HttpHeaders headers = response.headers();
      headers.map().forEach((k, v) -> System.out.println(k + ":" + v));
    } catch (IOException | InterruptedException e) {
      e.printStackTrace();
    }
  }

  public void sendPostRequestWorkout() {
    HttpClient client = HttpClient.newHttpClient();
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create("http://localhost:8080/api/users/Test/workoutSessions")) // Change to
            // your
            // actual endpoint
            .header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(jsonWorkout)).build();

    try {
      HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
      // Print response details
      System.out.println("Response status code: " + response.statusCode());
      System.out.println("Response body: " + response.body());
      HttpHeaders headers = response.headers();
      headers.map().forEach((k, v) -> System.out.println(k + ":" + v));
    } catch (IOException | InterruptedException e) {
      e.printStackTrace();
    }
  }

  public void sendPutRequestWorkout() {
    HttpClient client = HttpClient.newHttpClient();
    HttpRequest request =
        HttpRequest.newBuilder().uri(URI.create("http://localhost:8080/api/users/Test/workoutSessions/Workout")) // Change
                                                                                                                 // to
            // your
            // actual endpoint
            .header("Content-Type", "application/json").PUT(HttpRequest.BodyPublishers.ofString(jsonWorkout)).build();

    try {
      HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
      // Print response details
      System.out.println("Response status code: " + response.statusCode());
      System.out.println("Response body: " + response.body());
      HttpHeaders headers = response.headers();
      headers.map().forEach((k, v) -> System.out.println(k + ":" + v));
    } catch (IOException | InterruptedException e) {
      e.printStackTrace();
    }
  }

  public User sendGetRequest(String username) {
    HttpClient client = HttpClient.newHttpClient();
    HttpRequest request = HttpRequest.newBuilder().uri(URI.create("http://localhost:8080/api/users/" + username)) // Include
                                                                                                                  // the
                                                                                                                  // username
                                                                                                                  // in
                                                                                                                  // the
                                                                                                                  // URI
        .header("Content-Type", "application/json").GET().build();

    try {
      HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
      // Print response details
      System.out.println("Response status code: " + response.statusCode());
      System.out.println("Response body: " + response.body());

      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.registerModule(new AppModule());
      objectMapper.registerModule(new JavaTimeModule());
      User user = objectMapper.readValue(response.body(), User.class);


      HttpHeaders headers = response.headers();
      headers.map().forEach((k, v) -> System.out.println(k + ":" + v));

      return user;
    } catch (IOException | InterruptedException e) {
      e.printStackTrace();
      return null;
    }
  }

  public static void main(String[] args) {
    UserTestData userTestData = new UserTestData();

    userTestData.session.setDurationTime(LocalTime.of(1, 35));
    List<WorkoutSessionExercise> exercises = new ArrayList<>();
    exercises.add(new WorkoutSessionExercise("Test Exercise", Purpose.ABDOMINALS, Mechanics.ISOLATING, Force.PUSH));
    userTestData.session.setExerciseList(exercises);

    try {
      userTestData.jsonWorkout = userTestData.objectMapper.writeValueAsString(userTestData.session);
    } catch (JsonProcessingException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }

    User user = userTestData.sendGetRequest("Test");
    System.out.println(user);
  }
}
