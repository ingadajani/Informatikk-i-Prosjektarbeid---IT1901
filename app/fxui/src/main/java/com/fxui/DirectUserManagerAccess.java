package com.fxui;

import java.io.IOException;

import com.core.UserManager;
import com.core.WorkoutSession;
import com.json.AppPersistence;

public class DirectUserManagerAccess {

    private static DirectUserManagerAccess instance;
    
    private static UserManager userManager;

    private static AppPersistence appPersistence;

    private static String username;

    private static WorkoutSession currentWorkoutSession;

    private DirectUserManagerAccess(UserManager userManager) {
        DirectUserManagerAccess.userManager = userManager;
    }

    public static DirectUserManagerAccess getInstance(UserManager userManager) {
        if (instance == null) {
            instance = new DirectUserManagerAccess(userManager);
        }

        return instance;
    }

    public void setAppPersistence(AppPersistence appPersistence) {
        DirectUserManagerAccess.appPersistence = appPersistence;
    }

     // Returning a defensive copy of appPersistence
     public static AppPersistence getPersistence() {
        return appPersistence != null ? new AppPersistence(appPersistence) : null;
    }

    // Defensive copy of userManager
    public static UserManager getUserManager() {
        return userManager != null ? new UserManager(userManager) : null;
    }

    public static String getUsername() {
        return username;
    }

    public static void setUsername(String username) {
        DirectUserManagerAccess.username = username;
    }

     // Setter that makes a defensive copy to access a dynamic field as static
     public static void setCurrentWorkoutSession(WorkoutSession workoutSession) {
        DirectUserManagerAccess.currentWorkoutSession = new WorkoutSession(workoutSession);
    }

    // Getter that returns the defensive copy of a workoutSession
    public static WorkoutSession getCurrentWorkoutSession() {
        return new WorkoutSession(currentWorkoutSession);
    }

    public static void autoSaveUserManager() {
        if (appPersistence != null) {
            try {
                appPersistence.saveUserManager(userManager);
            } catch (IllegalStateException | IOException e) {
                e.printStackTrace();
            }
        }
    }

}
