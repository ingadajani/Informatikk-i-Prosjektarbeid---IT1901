package com.fxui;


import java.nio.file.Path;
import java.util.Optional;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.assertions.api.Assertions;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.service.query.EmptyNodeQueryException;

import com.core.User;
import com.core.UserManager;
import com.json.AppPersistence;

import javafx.geometry.VerticalDirection;
import javafx.scene.control.DialogPane;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class LoginTest {
    
    @BeforeAll
    public static void setupHeadless() {
        RepsAndRecordsUI.supportHeadless();
    }
    
    
    @Start
    private void start(Stage stage) throws Exception {

        System.out.println("Robot: " + System.getProperty("testfx.robot"));

        AppPersistence appPersistence = new AppPersistence();
        Path testFilePath = Path.of(getClass().getResource("test.json").toURI());
        appPersistence.setTestFile(testFilePath);

        UserManager userManager = appPersistence.loadUserManager();

        RepsAndRecordsUI.setUpTest(appPersistence, userManager);

        
        RepsAndRecordsUI mainApp = new RepsAndRecordsUI();
        mainApp.start(stage);


        Optional<User> user = DirectUserManagerAccess.getUserManager().getUsers().stream()
                                                                .filter(u -> u.getUsername().equals("tester"))
                                                                    .findFirst();

        if (user.isPresent()) {
            DirectUserManagerAccess.getUserManager().removeUser(user.get());
        }                                                        
    }
    
    @Test
    void testWrongCredentials(FxRobot robot) {
        
        robot.clickOn("#usernameTextField").write("Wrong")
        .clickOn("#passwordField").write("Wrong123!");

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
        robot.clickOn("#usernameTextField").write("Test");

        Assertions.assertThat(robot.lookup("#usernameTextField").queryAs(TextField.class).getText()).isEqualTo("Test");

        robot.clickOn("#passwordField").write("Test123!");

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


        robot.clickOn("#fullNameField").write("Test Testing")
        .clickOn("#eMailField").write("Test@Test.com")
        .clickOn("#userNameField").write("tester")
        .clickOn("#passwordField").write("Test123!")
        .scroll(8, VerticalDirection.DOWN)
        .clickOn("#confirmPasswordField").write("Test123!")
        .clickOn("#newUserTerms")
        .clickOn("#newUserButton");
    }
    
}
