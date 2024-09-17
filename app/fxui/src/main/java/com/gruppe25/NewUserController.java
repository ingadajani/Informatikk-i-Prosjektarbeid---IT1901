package com.gruppe25;

import java.io.IOException;

import javafx.fxml.FXML;

public class NewUserController {
    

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
        try {
            RepsAndRecordsUI.setRoot("mainPage");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
