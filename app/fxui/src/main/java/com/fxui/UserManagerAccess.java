package com.fxui;

import com.core.UserManager;
import com.core.WorkoutSession;

public interface UserManagerAccess {

  public UserManager getUserManager();

  public void setUserManager(UserManager userManager);

  public String getUsername();

  public void setUsername(String username);

  public WorkoutSession getCurrentWorkoutSession();

  public void setCurrentWorkoutSession(WorkoutSession workoutSession);

  void autoSaveUserManager();

  
}