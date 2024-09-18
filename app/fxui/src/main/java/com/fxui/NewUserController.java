package com.fxui;

import java.io.IOException;

import com.core.PasswordValidation;
import com.core.User;
import com.core.UserManager;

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
        this.userManager = UserManager.getUserManager();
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
            showError("Password must be at least 8 characters long, " +
                            "contain at least one uppercase letter, " +
                            "one lowercase letter, one digit, and one special character.");
        }
        
        if (!passwordField.getText().equals(confirmPasswordField.getText())) {
            showError("Passwordfields must be equal");
        }

        String eMail = eMailField.getText();
        String userName = userNameField.getText();
        String fullName = fullNameField.getText();
        String password = passwordField.getText();

        if (eMail.isBlank() || userName.isBlank() || fullName.isBlank()) {
            showError("Please fill in all the fields");
        }

        User user = new User(userName, password, fullName, eMail);

        userManager.addUser(user);

        System.out.println("User successfully created");

        loadMainPage();
    }

    private void loadMainPage() {
        try {
            RepsAndRecordsUI.setRoot("mainPage");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showError(String errorMessage) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Password Validation Error");
        alert.setHeaderText("Invalid Password");
        alert.setContentText(errorMessage);
        alert.getDialogPane().setMinSize(200, 200);
        alert.getDialogPane().setMaxSize(250, 400);
        alert.showAndWait();
    }
}
