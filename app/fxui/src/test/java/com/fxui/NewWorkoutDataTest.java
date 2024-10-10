package com.fxui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Path;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.assertions.api.Assertions;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import com.core.UserManager;
import com.core.enums.Intensity;
import com.core.enums.Type;
import com.fxui.util.LoadPage;
import com.json.AppPersistence;

import javafx.scene.control.DialogPane;
import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class NewWorkoutDataTest {

    @BeforeAll
    public static void setupHeadless() {
        RepsAndRecordsUI.supportHeadless();
    }

    @Start
    private void start(Stage stage) throws Exception {

        AppPersistence appPersistence = new AppPersistence();
        Path testFilePath = Path.of(getClass().getResource("test.json").toURI());
        appPersistence.setTestFile(testFilePath);

        UserManager userManager = appPersistence.loadUserManager();

        
        RepsAndRecordsUI.setUpTest(appPersistence, userManager);
        
        RepsAndRecordsUI mainApp = new RepsAndRecordsUI();
        mainApp.start(stage);
        
        DirectUserManagerAccess.getInstance().setUsername("Test");
        
        // Resetting the workout session list for each test
        DirectUserManagerAccess.getInstance().getUserManager().getUsers().stream().filter((u) -> u.getUsername().equals(DirectUserManagerAccess.getInstance().getUsername())).findFirst().get().setWorkoutList(new ArrayList<>());
        
        LoadPage.loadPage("newWorkoutData");
    }

    @Test
    void testEmptyFields(FxRobot robot) {
        robot.clickOn("#finishedButton");

        // Should open an error display:

        DialogPane dialogPane = robot.lookup(".dialog-pane").queryAs(DialogPane.class);

        Assertions.assertThat(dialogPane).isNotNull();
    }

    @Test
    void testFilledFields(FxRobot robot) {
        robot.clickOn("#newWorkoutName");
        robot.write("New Test Workout");

        robot.clickOn("STRENGTH");

        robot.clickOn("HIGH");

        robot.clickOn("#finishedButton");
        
        Assertions.assertThat(robot.lookup("#newWorkoutPage")).isNotNull();

        robot.clickOn("#workoutCloseButton");

        robot.clickOn("#closeAndSaveButton");

        assertEquals("New Test Workout", DirectUserManagerAccess.getInstance().getCurrentWorkoutSession().getName());
        assertEquals(Type.STRENGTH, DirectUserManagerAccess.getInstance().getCurrentWorkoutSession().getType());
        assertEquals(Intensity.HIGH, DirectUserManagerAccess.getInstance().getCurrentWorkoutSession().getIntensity());

    }

    @Test
    void testReturnbutton(FxRobot robot) {
        robot.clickOn("#returnButton");

        Assertions.assertThat(robot.lookup("#mainPage")).isNotNull();
    }
    
}
