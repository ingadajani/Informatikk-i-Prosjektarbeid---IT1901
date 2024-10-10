package com.fxui;

import java.nio.file.Path;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.api.FxRobotException;
import org.testfx.assertions.api.Assertions;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import com.core.Exercise;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;
import com.fxui.util.LoadPage;
import com.json.AppPersistence;

import javafx.scene.control.ListView;
import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class NewWorkoutTest {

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

        DirectUserManagerAccess.getInstance().setCurrentWorkoutSession(new WorkoutSession());
        
        LoadPage.loadPage("newWorkout");
    }
    
    
    @Test
    void testAddNewWorkout(FxRobot robot) {
        robot.sleep(100);
        robot.clickOn("#newExerciseButton");
        robot.sleep(100);
        
        ListView<Exercise> exerciseDatabaseListView = robot.lookup("#exerciseListPage").lookup("#exerciseListView").queryListView();
        
        int itemCount = exerciseDatabaseListView.getItems().size();
        assertNotEquals(0, itemCount);
        
        robot.moveTo(exerciseDatabaseListView);
        Random random = new Random();
        int randomIndex = random.nextInt(itemCount);

        boolean found = false;
        String exerciseToFind = exerciseDatabaseListView.getItems().get(randomIndex).getExerciseName();
        int scrollAmount = 0;

        while (!found && scrollAmount < itemCount) {
            try {
                robot.clickOn(exerciseToFind);
                found = true;
            } catch (FxRobotException e) {
                robot.clickOn(".scroll-bar:vertical");  // Click on the vertical scrollbar
                robot.drag(".scroll-bar:vertical").dropBy(0, 200);  // Drag it down
                robot.sleep(500);
            }
        }

        robot.sleep(500);

        System.out.println(DirectUserManagerAccess.getInstance().getCurrentWorkoutSession().getExerciseList().get(0).getExerciseName());

        Assertions.assertThat(robot.lookup("#newWorkoutPage").lookup("#exerciseListView").queryListView().getItems().size()).isEqualTo(1);

        ListView<WorkoutSessionExercise> exerciseListView = robot.lookup("#newWorkoutPage").lookup("#exerciseListView").queryListView();

        robot.clickOn(exerciseListView.getItems().get(0).getExerciseName());

        // Should open the workout set window

        Assertions.assertThat(robot.listWindows().size()).isEqualTo(2);
        
        robot.clickOn("#addWarmupSetButton");

        Assertions.assertThat(robot.lookup("#exerciseSetPage").lookup("#warmupListView").queryListView().getItems().size()).isEqualTo(1);

        robot.clickOn("#addWorkoutSetButton");

        Assertions.assertThat(robot.lookup("#exerciseSetPage").lookup("#worksetListView").queryListView().getItems().size()).isEqualTo(1);

    }



}
