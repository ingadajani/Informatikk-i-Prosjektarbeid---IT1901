package com.fxui;


import java.net.URL;
import java.nio.file.Paths;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.assertions.api.Assertions;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.service.query.EmptyNodeQueryException;

import com.core.UserManager;
import com.json.AppPersistence;

import javafx.scene.control.DialogPane;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class FxuiTest {

    private static AppPersistence testPersistence;
    private static UserManager userManager;

    @BeforeAll
    public static void setUpClass() throws Exception {
        testPersistence = new AppPersistence();
        ClassLoader loader = FxuiTest.class.getClassLoader();
        URL resource = loader.getResource("com/fxui/test.json");
        testPersistence.setTestFile(Paths.get(resource.toURI()));

        userManager = testPersistence.loadUserManager();  // Data is loaded once here
}

    @Start
    private void start(Stage stage) throws Exception {
        
        DirectUserManagerAccess access = DirectUserManagerAccess.getInstance(userManager);
        access.setAppPersistence(testPersistence);

        RepsAndRecordsUI mainApp = new RepsAndRecordsUI(testPersistence);
        mainApp.start(stage);
    }
    
    @Test
    void testWrongCredentials(FxRobot robot) {
        
        robot.clickOn("#usernameTextField");
        robot.write("Wrong");

        robot.clickOn("#passwordField");
        robot.write("Wrong123!");

        // No such user should be in the database, so login button should display an error message.

        int initialWindowCount = robot.listWindows().size();

        robot.clickOn("#loginButton");

        Assertions.assertThat(robot.listWindows()).hasSize(initialWindowCount + 1);

        DialogPane dialogPane = robot.lookup(".dialog-pane").queryAs(DialogPane.class);

        Assertions.assertThat(dialogPane).isNotNull();
        Assertions.assertThat(dialogPane.getContentText()).contains("Enter your username and password");

        robot.clickOn("OK");

    }

    @Test
    void handleCorrectCredentials(FxRobot robot) {
        robot.clickOn("#usernameTextField");
        robot.write("Test");

        Assertions.assertThat(robot.lookup("#usernameTextField").queryAs(TextField.class).getText()).isEqualTo("Test");

        robot.clickOn("#passwordField");
        robot.write("Test123!");

        Assertions.assertThat(robot.lookup("#passwordField").queryAs(PasswordField.class).getText()).isEqualTo("Test123!");

        robot.clickOn("#loginButton");

        boolean isValid = DirectUserManagerAccess.getUserManager().validateUser("Test", "Test123!");
        System.out.println("ValidateUser result: " + isValid);
        System.out.println(DirectUserManagerAccess.getUserManager());

        Assertions.assertThat(robot.lookup("#mainPage")).isNotNull();

        try {
            DialogPane dialogPane = robot.lookup(".dialog-pane").queryAs(DialogPane.class);
            Assertions.assertThat(dialogPane).isNull();
        } catch (EmptyNodeQueryException e) {
            System.out.println("DialogPane not found, as expected.");
        }
    }

    @Test
    void testEmptyFields(FxRobot robot) {
        robot.clickOn("#loginButton");

        DialogPane dialogPane = robot.lookup(".dialog-pane").queryAs(DialogPane.class);

        Assertions.assertThat(dialogPane).isNotNull();
    }


    @Test
    void testHandleNewUser(FxRobot robot) {

        robot.clickOn("#newUserButton");

        // New scroll-pane form should open

        Assertions.assertThat(robot.lookup("#newUser")).isNotNull();
    }
    
}
