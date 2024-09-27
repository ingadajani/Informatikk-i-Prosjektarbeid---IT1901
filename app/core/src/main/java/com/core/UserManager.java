package com.core;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class UserManager {

    private List<User> userList;

    public UserManager() {
        userList = new ArrayList<>();
    }

    /**
     * 
     * @param user
     * @throws IOException
     * @throws IllegalArgumentException
     */

    public void addUser(User user) throws IOException, IllegalArgumentException {
        for (User userInList: userList) {
            if (userInList.getUsername().equals(user.getUsername())) {
                throw new IllegalArgumentException("A user with that name already exists!");
            }
        }
        userList.add(user);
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
