package com.fxui;

import java.io.IOException;

import com.core.User;
import com.core.UserManager;
import com.json.AppPersistence;

public class DirectUserManagerAccess {
    
    private static UserManager userManager;

    private static AppPersistence appPersistence;

    private static String username;

    public DirectUserManagerAccess(UserManager userManager) {
        DirectUserManagerAccess.userManager = userManager;
    }

    public void setAppPersistence(AppPersistence appPersistence) {
        DirectUserManagerAccess.appPersistence = appPersistence;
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
