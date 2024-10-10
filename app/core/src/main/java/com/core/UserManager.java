package com.core;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import com.core.comparators.UserComparator;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.json.internal.AppModule;

public class UserManager {

    private List<User> userList = new ArrayList<>();
    private List<Exercise> exerciseDatabase;

    public UserManager() {
        loadExercises();
    }

    // Copy constructor
    public UserManager(UserManager userManager) {
        this.userList = new ArrayList<>(userManager.userList); 
        this.exerciseDatabase = new ArrayList<>(userManager.exerciseDatabase);
    }

    private void loadExercises() {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new AppModule());
        
        try (InputStream inputStream = getClass().getResourceAsStream("/com/json/defaultExercises.json")) {
            if (inputStream == null) {
                throw new FileNotFoundException("Resource not found: com/json/defaultExercises.json");
            }
            
        exerciseDatabase = objectMapper.readValue(inputStream, new TypeReference<List<Exercise>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            exerciseDatabase = new ArrayList<>(); // Initialize to an empty list on failure
        }
    }

    public List<Exercise> getExerciseDatabase() {
        return new ArrayList<Exercise>(exerciseDatabase);
    }

    public User createNewUser(
        String username, 
        String password, 
        String fullName, 
        String eMail
    ) {
        User newUser = new User(username, password, fullName, eMail, new ArrayList<>(exerciseDatabase));
        
        UserComparator userComparator = new UserComparator();

        for (User userInList: userList) {
            if (userComparator.compare(userInList, newUser) == 0) {
                throw new IllegalArgumentException("A user with that name already exists!");
            }
        }

        addUser(newUser);

        return newUser;
    }

    /**
     * 
     * @param user
     * @throws IOException
     * @throws IllegalArgumentException
     */

    public void addUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User can not be null");
        }

        UserComparator comparator = new UserComparator();

        for (User userInList: userList) {
            if(comparator.compare(userInList, user) == 0) {
                throw new IllegalArgumentException("Such a user already exists!");
            }
        }
        userList.add(user);
    }

    /**
     * 
     * @param user
     */

    public void removeUser(User user) {
        if (!userList.contains(user) || user == null) {
            throw new NoSuchElementException("No such user exists");
        }

        userList.remove(user);
    }

    /**
     * 
     * @return
     */

    public List<User> getUsers() {
        return userList;
    }

    /**
     * 
     * @param username
     * @param password
     * @return
     */

    public boolean validateUser(String username, String password) {
        boolean userValidated = false;
        for (User user : userList) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                userValidated = true;
            }
        }

        return userValidated;
    }

    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();
        string.append("users: [");
        for (User user : userList) {
            string.append(user + ", ");
        }

        if (!userList.isEmpty()) {
            string.deleteCharAt(string.lastIndexOf(","));
            string.deleteCharAt(string.lastIndexOf(" "));
        }
        
        string.append("]");
        return string.toString();
    }
}
