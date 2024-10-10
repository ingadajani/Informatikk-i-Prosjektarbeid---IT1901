package com.fxui;

import java.io.IOException;

import com.core.PasswordValidation;
import com.core.UserManager;
import com.fxui.util.DisplayErrorMessage;
import com.fxui.util.LoadPage;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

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
    private CheckBox newUserTerms;

    @FXML
    private Label errorLabel;

    @FXML
    void initialize() {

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

        if (!newUserTerms.isSelected()) {
            DisplayErrorMessage.showError("You must agree to our terms and services",
            "Terms and Services Error",
            "Unchecked box");
        } else {
        
            String eMail = eMailField.getText();
            String userName = userNameField.getText();
            String fullName = fullNameField.getText();
            String password = passwordField.getText();

            if (eMail.isBlank() || userName.isBlank() || fullName.isBlank()) {
                DisplayErrorMessage.showError("Please fill in all the fields", 
                "Form Validation Error", 
                "Empty Fields");
            } else {

                DirectUserManagerAccess holder = DirectUserManagerAccess.getInstance();

                UserManager newUserManager = holder.getUserManager();
                newUserManager.createNewUser(userName, password, fullName, eMail);
                holder.setUserManager(newUserManager);

                holder.autoSaveUserManager();

                holder.setUsername(userName);

                System.out.println("User successfully created");

                Platform.runLater(() -> LoadPage.loadPage("mainPage"));
            }
        }
    }
}
