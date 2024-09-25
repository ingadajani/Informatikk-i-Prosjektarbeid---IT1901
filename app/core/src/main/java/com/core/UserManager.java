package com.core;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class UserManager {
    
    private static UserManager instance;
    private List<User> userList;
    private UserSaver userSaver;

    private UserManager(UserSaver userSaver) {
        userList = new ArrayList<>();
        this.userSaver = userSaver;
        
        // try {
        //     userList.addAll(userSaver.loadAllUsers());
        // } catch (IOException e) {
        //     e.printStackTrace();
        // }
    }

    public static UserManager getUserManager(UserSaver userSaver) {

        if (instance == null) {
            instance = new UserManager(userSaver);
        }

        return instance;
    }

    /**
     * 
     * @param user
     * @throws IOException
     */

    public void addUser(User user) throws IOException {
        userList.add(user);
        user.generateUserId(userList.size());
        // userSaver.saveUser(user);
    }

    /**
     * 
     * @param user
     */

    public void removeUser(User user) {
        if (!userList.contains(user)) {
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

}
