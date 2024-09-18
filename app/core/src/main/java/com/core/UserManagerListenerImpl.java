package com.core;

public class UserManagerListenerImpl implements UserManagerListener {


    @Override
    public void onUserAdded(User user) {
        // saveUserToFile(user); //TODO Implementere lagre bruker til fil metode
        System.out.println("Bruker ble lagret til fil");
    }
    
}
