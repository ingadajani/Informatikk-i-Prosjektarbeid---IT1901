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
        if (appPersistence == null) {
            DirectUserManagerAccess.appPersistence = appPersistence;
            System.out.println("no persistence set yet");
        }
    }

    public static AppPersistence getPersistence() {
        return appPersistence;
    }

    public static UserManager getUserManager() {
        return userManager;
    }

    public static String getUsername() {
        return username;
    }

    public static void setUsername(String username) {
        DirectUserManagerAccess.username = username;
    }

    public static void setCurrentWorkoutSession(WorkoutSession workoutSession) {
        DirectUserManagerAccess.currentWorkoutSession = workoutSession;
    }

    public static WorkoutSession getCurrentWorkoutSession() {
        return currentWorkoutSession;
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
