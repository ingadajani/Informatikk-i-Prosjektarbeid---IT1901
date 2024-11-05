package com.restserver;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.core.Exercise;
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

    public List<String> getAllUsernames() {
        return userManager.getUsers().stream().map(User::getUsername).collect(Collectors.toList());
    }

    public void addUser(User user) {
        userManager.addUser(user);
    }

    public void setUserManager(UserManager userManager) {
        this.userManager = userManager;
    }

    public User createUser(User user) {
        return userManager.createNewUser(user.getUsername(), user.getPassword(), user.getFullName(), user.getEmail());
    }

    public User getUserByUsername(String username) {

        return userManager.getUsers().stream().filter((u) -> u.getUsername().equals(username)).findAny()
                .orElseThrow(() -> new NoSuchElementException());
    }

    public List<Exercise> getExercisesByUsername(String username) {
        User user = userManager.getUsers().stream().filter((u) -> u.getUsername().equals(username)).findAny()
                .orElseThrow(() -> new NoSuchElementException());
        return user.getExerciseDatabase();
    }

    public Exercise addExerciseToUser(String username, Exercise exercise) {
        User user = userManager.getUsers().stream().filter((u) -> u.getUsername().equals(username)).findAny()
                .orElseThrow(() -> new NoSuchElementException());
        user.addExercise(exercise);
        System.out.println("##############################Added Exercise: " + exercise);  // Debug line
        return exercise;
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

    public Object createExercise(String username, Exercise newExercise) {
        User user = userManager.getUsers().stream().filter((u) -> u.getUsername().equals(username)).findAny()
                .orElseThrow(() -> new NoSuchElementException());
        user.addExercise(newExercise);
        return newExercise;
    }
}
