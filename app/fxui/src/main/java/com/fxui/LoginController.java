package com.fxui;

import java.io.IOException;

import com.core.UserManager;
import com.fxui.util.DisplayErrorMessage;
import com.fxui.util.LoadPage;
import com.json.AppPersistence;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    private AppPersistence appPersistence;

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField passwordField;

    @FXML
    public void initialize() {
        
    }
    
    /*
     * TODO:
     * 
     * Implementere validering av input,
     * 
     * Skal ikke kunne logge inn uten at brukernavn og passord eksisterer i databasen,
     * og at det stemmer overens med det som er lagret.
     */
    

    @FXML
    void handleLoginButton() {

        String username = usernameTextField.getText();
        String password = passwordField.getText();
        
        if (username.isBlank() || password.isBlank()) {
            DisplayErrorMessage.showError("Enter your username and password",
            "Field Validation Error",
            "Empty Fields");
        } else {
            if (!DirectUserManagerAccess.getUserManager().validateUser(username, password)) {
                DisplayErrorMessage.showError("Enter your username and password",
                "Field Validation Error",
                "Invalid username or Password");
            } else {
                DirectUserManagerAccess.setUsername(username);
                LoadPage.loadPage("mainPage");
            }
        }
    }

    @FXML
    void handleNewUser() {
        LoadPage.loadPage("newUser");
    }

    private UserManager getInitialUserManager() {
        UserManager userManager = null;

        
        if (appPersistence != null) {
            try {
                userManager = appPersistence.loadUserManager();
            } catch (IOException | IllegalStateException e) {
                System.out.println("Couldn't load userManager from local file");
                e.printStackTrace();
            }
        }

        // If data was not loaded, create a new user manager.

        if (userManager == null) {
            userManager = new UserManager();
        }

        return userManager;
    }
}
