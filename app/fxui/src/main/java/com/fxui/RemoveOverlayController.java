package com.fxui;

import java.util.List;
import java.util.stream.Collectors;
import com.core.Exercise;
import com.core.User;
import com.fxui.util.GetUser;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class RemoveOverlayController {

  @FXML
  private Button closeButton;

  private Exercise exercise;

  private ListView<Exercise> exerciseListView;

  @FXML
  void handleAcceptButton() {
    String name = exercise.getExerciseName();
    User user = GetUser.getUser();
    List<Exercise> newExerciseList = user.getExerciseDatabase().stream()
        .filter(event -> !event.getExerciseName().equals(name)).collect(Collectors.toList());
    user.setExercises(newExerciseList);

    exerciseListView.getItems().remove(exercise);
    UserManagerAccessProvider.getInstance().autoSaveUserManager();
    closeWindow();
  }

  @FXML
  void handleCloseButton() {
    closeWindow();
  }

  public void setExercise(Exercise exercise) {
    this.exercise = exercise;
  }

  public void setListView(ListView<Exercise> exerciseListView) {
    this.exerciseListView = exerciseListView;
  }

  private void closeWindow() {
    Stage stage = (Stage) closeButton.getScene().getWindow();
    stage.close();
  }
}
