package com.fxui;

import com.core.UserManager;
import com.core.WorkoutSession;
import com.json.AppPersistence;
import java.io.IOException;

/**
 * Singleton Pattern that allow all classes in the folder to access information.
 */
public class DirectUserManagerAccess {

  private static DirectUserManagerAccess instance;

  private UserManager userManager;

  private AppPersistence appPersistence;

  private String username;

  private WorkoutSession currentWorkoutSession;

  private DirectUserManagerAccess() {
  }

  /**
   * Creates and returns a singleton pattern instance.
   * This instance holds accessible information about:
   * UserManager, AppPersistence, the current WorkoutSession and
   * the current username.

   * @return Singleton instance of DirectUserManagerAccess.
   */
  public static synchronized DirectUserManagerAccess getInstance() {

    if (instance == null) {
      instance = new DirectUserManagerAccess();
    }

    return instance;
  }

  public AppPersistence getAppPersistence() {
    return appPersistence;
  }

  public void setAppPersistence(AppPersistence appPersistence) {
    this.appPersistence = appPersistence;
  }

  public UserManager getUserManager() {
    return userManager;
  }

  public void setUserManager(UserManager userManager) {
    this.userManager = userManager;
  }

  public String getUsername() {
    return this.username;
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

  /**
   * Automatically save the UserManager to file.
   */
  public void autoSaveUserManager() {
    if (appPersistence != null) {
      try {
        appPersistence.saveUserManager(userManager);
      } catch (IllegalStateException | IOException e) {
        e.printStackTrace();
      }
    }
  }

}
