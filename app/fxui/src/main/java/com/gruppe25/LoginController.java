package com.gruppe25;

import java.io.IOException;

import javafx.fxml.FXML;

public class LoginController {
    

    @FXML
    void handleLoginButton() {
        try {
            RepsAndRecordsUI.setRoot("mainPage");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleNewUser() {
        try {
            RepsAndRecordsUI.setRoot("newUser");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
