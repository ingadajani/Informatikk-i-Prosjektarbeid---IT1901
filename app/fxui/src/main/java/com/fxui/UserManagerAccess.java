package com.fxui;

import com.core.UserManager;
import com.core.WorkoutSession;
import com.json.AppPersistence;

public interface UserManagerAccess {

    public AppPersistence getAppPersistence();

  public void setAppPersistence(AppPersistence appPersistence);

  public UserManager getUserManager();

  public void setUserManager(UserManager userManager);

  public String getUsername();

  public void setUsername(String username);

  public WorkoutSession getCurrentWorkoutSession();

  public void setCurrentWorkoutSession(WorkoutSession workoutSession);

  
}