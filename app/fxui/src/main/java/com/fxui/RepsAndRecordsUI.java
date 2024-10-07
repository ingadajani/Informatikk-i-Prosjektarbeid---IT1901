package com.fxui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

import com.core.UserManager;
import com.json.AppPersistence;

/**
 * JavaFX App
 */
public class RepsAndRecordsUI extends Application {

    private static Scene scene;
    
    private AppPersistence appPersistence;

    public RepsAndRecordsUI(AppPersistence testPersistence) {
        this.appPersistence = testPersistence;
    }

    @Override
    public void start(Stage stage) throws IOException {

        if (appPersistence == null) {
            this.appPersistence = new AppPersistence();
            appPersistence.setSaveFile("users.json");
        }
        DirectUserManagerAccess directUserManagerAccess = DirectUserManagerAccess.getInstance(getInitialUserManager());
        directUserManagerAccess.setAppPersistence(appPersistence);

        // Can uncomment this if we want to add a shutdown hook save functionality

        // Runtime.getRuntime().addShutdownHook(new Thread(() -> {
        //     DirectUserManagerAccess.autoSaveUserManager();
        // }));


        scene = new Scene(loadFXML("login"), 320, 568);
        stage.setScene(scene);
        stage.show();
    }

    // Bruker denne metoden for å bytte mellom scene's

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    public static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(RepsAndRecordsUI.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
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

    public static void main(String[] args) {
        launch();
    }


}