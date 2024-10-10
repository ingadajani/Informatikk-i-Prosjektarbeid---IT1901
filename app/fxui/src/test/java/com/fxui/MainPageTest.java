package com.fxui;

import java.nio.file.Path;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.assertions.api.Assertions;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import com.core.UserManager;
import com.fxui.util.LoadPage;
import com.json.AppPersistence;

import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class MainPageTest {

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

        // Resetting the exercise database for the user between tests
        DirectUserManagerAccess.getInstance().getUserManager().getUsers().stream()
                                                                .filter((u) -> u.getUsername().equals(DirectUserManagerAccess.getInstance().getUsername()))
                                                                    .findFirst()
                                                                        .get()
                                                                            .setExercises(DirectUserManagerAccess.getInstance().getUserManager().getExerciseDatabase());

        LoadPage.loadPage("mainPage");
    }

    @Test
    void testClickExercises(FxRobot robot) {
        robot.clickOn("#exerciseTab");

        robot.lookup("#exercisesAnchorPane").queryAs(AnchorPane.class);

        ListView<?> listView = robot.lookup("#exerciseDatabaseListView").queryAs(ListView.class);

        // Check to see if the user has its exercise database:

        Assertions.assertThat(listView).isNotNull();
        Assertions.assertThat(listView.getItems()).isNotEmpty();
    }

    @Test
    void handleAddNewExercise(FxRobot robot) {

        robot.clickOn("#exerciseTab");

        int initialWindowCount = robot.listWindows().size();

        robot.clickOn("#addNewExercise");

        // Clicking that button should add an overlay window:

        Assertions.assertThat(robot.listWindows()).hasSize(initialWindowCount + 1);

        robot.clickOn("#newExerciseName");
        robot.write("Test Exercise");

        robot.clickOn("Arms");

        robot.clickOn("Compound");

        robot.clickOn("Pull");

        robot.clickOn("#saveButton");
    }

    @Test
    void testClickNewExercise(FxRobot robot) {

        robot.clickOn("#newWorkoutButton");

        // This should open a new page with id: newWorkoutDataPage:

        Assertions.assertThat(robot.lookup("#newWorkoutDataPage")).isNotNull();
    }
    
}
