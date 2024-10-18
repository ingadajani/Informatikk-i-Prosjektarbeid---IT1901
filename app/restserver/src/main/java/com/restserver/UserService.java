package com.restserver;

import java.io.IOException;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.core.User;
import com.core.UserManager;
import com.json.AppPersistence;

@Service
public class UserService {

  private UserManager userManager;
  private AppPersistence appPersistence;

  public UserService(UserManager userManager) {
    this.userManager = userManager;
    this.appPersistence = new AppPersistence();
    appPersistence.setSaveFile("restserver-users.json");
  }

  public UserService() {
    this(createDefaultUserManager());
  }

  private static UserManager createDefaultUserManager() {
    return new UserManager();
  }

  public UserManager getUserManager() {
    return userManager;
  }

  public void setUserManager(UserManager userManager) {
    this.userManager = userManager;
  }

  public User createUser(User user) {
    return userManager.createNewUser(user.getUsername(), user.getPassword(), user.getFullName(), user.getEmail());
  }

  public User getUserByUsername(String username) {

    Optional<User> user = userManager.getUsers().stream().filter((u) -> u.getUsername().equals(username)).findAny();
    if (!user.isPresent()) {
      throw new NullPointerException("No such user exists");
    }

    return user.get();
  }

  public void autoSaveUserManager() {
    if (appPersistence != null) {
      try {
        appPersistence.saveUserManager(userManager);
      } catch (IllegalArgumentException | IOException e) {
        System.out.println("Could not save user manager");
      }
    }
  }
}
