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

    public static void supportHeadless() {
        if (Boolean.getBoolean("headless")) {
          System.setProperty("testfx.robot", "glass");
          System.setProperty("testfx.headless", "true");
          System.setProperty("prism.order", "sw");
          System.setProperty("prism.text", "t2k");
          System.setProperty("java.awt.headless", "true");
        } else {
            System.out.println("No headless settings are set");
        }
      }
    
    private static Scene scene;

    private AppPersistence appPersistence;

    @Override
    public void start(Stage stage) throws IOException {

        DirectUserManagerAccess holder = DirectUserManagerAccess.getInstance();

        if (holder.getUserManager() == null ||
            holder.getAppPersistence() == null) {

            this.appPersistence = new AppPersistence();
            appPersistence.setSaveFile("users.json");

            holder.setAppPersistence(appPersistence);
            holder.setUserManager(getInitialUserManager());

        }

        // Can uncomment this if we want to add a shutdown hook save functionality

        // Runtime.getRuntime().addShutdownHook(new Thread(() -> {
        //     DirectUserManagerAccess.autoSaveUserManager();
        // }));

        initScene(stage);
        stage.show();
    }

    private void initScene(Stage stage) throws IOException {
        scene = new Scene(loadFXML("login"), 320, 568);
        scene.getStylesheets().add(RepsAndRecordsUI.class.getResource("styles.css").toExternalForm());
        stage.setScene(scene);
    }

    // Bruker denne metoden for å bytte mellom scene's

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(RepsAndRecordsUI.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void setUpTest(AppPersistence appPersistence, UserManager userManager) {
        DirectUserManagerAccess holder = DirectUserManagerAccess.getInstance();
        holder.setAppPersistence(appPersistence);
        holder.setUserManager(userManager);
    }

    private UserManager getInitialUserManager() {
        UserManager userManager = null;

        
        if (appPersistence != null) {
            try {
                userManager = appPersistence.loadUserManager();
            } catch (IOException | IllegalStateException e) {
                System.out.println("Couldn't load userManager from local file, creating new file. . .");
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