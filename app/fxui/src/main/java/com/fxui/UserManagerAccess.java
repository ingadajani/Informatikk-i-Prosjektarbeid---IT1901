package com.fxui;

import com.core.User;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.json.AppPersistence;

public interface UserManagerAccess {

  public UserManager getUserManager();

  public void setUserManager(UserManager userManager);

  public String getUsername();

  public void setUsername(String username);

  public WorkoutSession getCurrentWorkoutSession();

  public void setCurrentWorkoutSession(WorkoutSession workoutSession);

  public void autoSaveUserManager();

  public AppPersistence getAppPersistence();

  public User createUser(User user);

  public void setAppPersistence(AppPersistence appPersistence);
}
