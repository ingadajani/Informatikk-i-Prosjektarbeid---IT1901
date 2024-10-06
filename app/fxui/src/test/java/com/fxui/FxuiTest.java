package com.fxui;


import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import java.nio.file.Path;
import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.testfx.api.FxRobot;
import org.testfx.assertions.api.Assertions;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.service.query.EmptyNodeQueryException;

import com.core.UserManager;
import com.fxui.util.GetUser;
import com.json.AppPersistence;

import javafx.scene.control.DialogPane;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class FxuiTest {

    private MockedStatic<DirectUserManagerAccess> mockDirectUserManagerAccess;
    
    @Start
    private void start(Stage stage) throws Exception {
        UserManager mockUserManager = mock(UserManager.class);
        when(mockUserManager.validateUser("Test", "Test123!")).thenReturn(true);
        DirectUserManagerAccess.getInstance(mockUserManager);
        
        AppPersistence mockAppPersistence = mock(AppPersistence.class);
        Path testFilePath = Path.of("C:\\Users\\chris\\OneDrive\\Skrivebord\\ITPGruppe\\gr2425\\app\\fxui\\src\\test\\java\\resources\\com\\fxui\\test.json");
        when(mockAppPersistence.getFilePath()).thenReturn(testFilePath);

        RepsAndRecordsUI mainApp = new RepsAndRecordsUI();
        mainApp.start(stage);
    }

    @BeforeEach
    public void setUp() {
        
        mockDirectUserManagerAccess = Mockito.mockStatic(DirectUserManagerAccess.class);

        UserManager mockUserManager = mock(UserManager.class);
        when(mockUserManager.validateUser("Test", "Test123!")).thenReturn(true);

        mockDirectUserManagerAccess.when(DirectUserManagerAccess::getUserManager).thenReturn(mockUserManager);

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

    @AfterEach
    public void tearDown() {
        mockDirectUserManagerAccess.close();
    }
    
}
