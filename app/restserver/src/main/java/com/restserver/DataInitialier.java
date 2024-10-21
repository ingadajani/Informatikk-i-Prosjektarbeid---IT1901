package com.restserver;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.core.User;
import com.core.UserManager;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.json.internal.AppModule;

@Component
public class DataInitialier implements CommandLineRunner {

  @Autowired
  private UserService userService;

  @Override
  public void run(String... args) throws Exception {
    Path filePath = Paths.get(System.getProperty("user.home"), "restserver-users.json");

    List<String> lines = Files.readAllLines(filePath);

    String content = String.join("", lines);

    UserManager userManager = parseJsonToUsers(content);

    userManager.getUsers().forEach(userService::addUser);
  }

  private UserManager parseJsonToUsers(String content) throws JsonMappingException, JsonProcessingException {
    ObjectMapper objectMapper = new ObjectMapper();
    objectMapper.registerModule(new AppModule());
    objectMapper.registerModule(new JavaTimeModule());
    return objectMapper.readValue(content, UserManager.class);
  }
}
