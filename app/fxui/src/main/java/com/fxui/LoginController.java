package com.fxui;

import java.io.IOException;

import com.core.UserManager;
import com.fxui.util.DisplayErrorMessage;
import com.fxui.util.LoadPage;
import com.rest.FileSaving;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField passwordField;

    private UserManager userManager;

    @FXML
    public void initialize() {
        FileSaving fileSaver = new FileSaving();
        this.userManager = UserManager.getUserManager(fileSaver);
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
        }
        
        if (!userManager.validateUser(username, password)) {
            DisplayErrorMessage.showError("Enter your username and password",
             "Field Validation Error",
            "Invalid username or Password");
        } else {
            System.out.println(userManager.getUsers());
            LoadPage.loadPage("mainPage");
        }
    }

    @FXML
    void handleNewUser() {
        LoadPage.loadPage("newUser");
    }
}
