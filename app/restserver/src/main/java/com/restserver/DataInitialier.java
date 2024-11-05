package com.restserver;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
<<<<<<< HEAD
import org.springframework.context.annotation.Profile;
=======
>>>>>>> 5e43f8e0812f404ebdd92d6060e71e37f6f1fcc3
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.core.UserManager;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.json.AppPersistence;

@Component
@Profile("!test")
public class DataInitialier implements CommandLineRunner {

    @Autowired
    private UserService userService;

  @Override
  public void run(String... args) throws Exception {
    Path filePath = Paths.get(System.getProperty("user.home"), "restserver-users.json");
    String content;

    if (Files.exists(filePath)) {
      List<String> lines = Files.readAllLines(filePath);
      content = String.join("", lines);
    } else {
      ClassPathResource resource = new ClassPathResource("restserver-users-test.json");
      try (InputStream inputStream = resource.getInputStream()) {
        content = new String(inputStream.readAllBytes());
      }
<<<<<<< HEAD
    }

        UserManager userManager = parseJsonToUsers(content);
        userManager.getUsers().forEach(userService::addUser);
=======
>>>>>>> 5e43f8e0812f404ebdd92d6060e71e37f6f1fcc3
    }

    UserManager userManager = parseJsonToUsers(content);
    userManager.getUsers().forEach(userService::addUser);
  }

    private UserManager parseJsonToUsers(String content) throws JsonMappingException, JsonProcessingException {
        AppPersistence appPersistence = new AppPersistence();
        ObjectMapper objectMapper = appPersistence.getObjectMapper();
        return objectMapper.readValue(content, UserManager.class);
    }
}
