package com.core;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class UserManager {
    
    private static UserManager instance;
    private List<User> userList;
    private List<UserManagerListener> listeners = new ArrayList<>();

    private UserManager() {
        userList = new ArrayList<>();
        listeners.add(new UserManagerListenerImpl());
        userList.add(new User("chripaul", "Mjau123!"));
        // Metode her som loader alle brukere fra databasen inn i userList TODO //
    }

    public static UserManager getUserManager() {

        if (instance == null) {
            instance = new UserManager();
        }

        return instance;
    }

    private void notifyUserAdded(User user) {
        for (UserManagerListener listener : listeners) {
            listener.onUserAdded(user);
        }
    }

    public void addUser(User user) {
        userList.add(user);
        notifyUserAdded(user);
    }

    public void removeUser(User user) {
        if (!userList.contains(user)) {
            throw new NoSuchElementException("No such user exists");
        }

        userList.remove(user);
    }

    public List<User> getUsers() {
        return userList;
    }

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
