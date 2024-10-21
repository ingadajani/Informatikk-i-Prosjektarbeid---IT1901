package com.restserver;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.core.User;
import com.core.UserManager;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.json.internal.AppModule;

public class UserTestData {

  ObjectMapper objectMapper = new ObjectMapper();

  UserManager userManager = new UserManager();
  User user = userManager.createNewUser("Test", "Test123!", "Test Testing", "Test@testmail.com");

  String json;


  public UserTestData() {
    generateStringData();
  }


  private void generateStringData() {
    objectMapper.registerModule(new AppModule());
    objectMapper.registerModule(new JavaTimeModule());

    try {
      json = objectMapper.writeValueAsString(user);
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

  public void sendGetRequest(String username) {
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
      HttpHeaders headers = response.headers();
      headers.map().forEach((k, v) -> System.out.println(k + ":" + v));
    } catch (IOException | InterruptedException e) {
      e.printStackTrace();
    }
  }

  public static void main(String[] args) {
    UserTestData userTestData = new UserTestData();
    userTestData.sendPostRequest();
  }
}
