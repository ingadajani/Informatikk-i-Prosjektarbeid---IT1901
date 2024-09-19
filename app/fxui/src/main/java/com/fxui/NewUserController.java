package com.fxui;

import java.io.IOException;

import com.core.PasswordValidation;
import com.core.User;
import com.core.UserManager;
import com.fxui.util.DisplayErrorMessage;
import com.fxui.util.LoadPage;
import com.rest.FileSaving;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class NewUserController {

    @FXML
    private TextField fullNameField;

    @FXML
    private TextField eMailField;

    @FXML
    private TextField userNameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private Label errorLabel;

    private UserManager userManager;

    @FXML
    void initialize() {
        FileSaving fileSaver = new FileSaving();

        this.userManager = UserManager.getUserManager(fileSaver);
    }

    /*
     * TODO:
     * 
     * Må implementere logikk for å hente ut informasjon.
     * Må også implementere lagringslogikk
     */

    @FXML
    void handleReturnButton() {
        try {
            RepsAndRecordsUI.setRoot("login");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleCreateNewUser() {

        if (!PasswordValidation.validatePassword(passwordField.getText())) {
            DisplayErrorMessage.showError("Password must be at least 8 characters long, " +
                            "contain at least one uppercase letter, " +
                            "one lowercase letter, one digit, and one special character.",
                             "Password Validation Error",
                            "Invalid Password");
        }
        
        if (!passwordField.getText().equals(confirmPasswordField.getText())) {
            DisplayErrorMessage.showError("Passwordfields must be equal", 
            "Password Validation Error", 
            "Invalid Password");
        }

        int userId = userManager.getUsers().size() + 1;
        String eMail = eMailField.getText();
        String userName = userNameField.getText();
        String fullName = fullNameField.getText();
        String password = passwordField.getText();

        if (eMail.isBlank() || userName.isBlank() || fullName.isBlank()) {
            DisplayErrorMessage.showError("Please fill in all the fields", 
            "Form Validation Error", 
            "Empty Fields");
        } else {

            User user = new User(userName, password, fullName, eMail);

            try {
                userManager.addUser(user);
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            System.out.println("User successfully created");

            LoadPage.loadPage("mainPage");
        }
    }
}
