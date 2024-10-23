package com.restserver;

import java.util.List;
import org.springframework.stereotype.Service;
import com.core.User;
import com.core.WorkoutSession;

@Service
public class WorkoutSessionService {

  private User currentUser;

  public void setCurrentUser(User currentUser) {
    this.currentUser = currentUser;
  }

  public List<WorkoutSession> getAllSessions() {
    if (currentUser == null) {
      throw new IllegalStateException("User must be set before retrieving all sessions");
    }
    return currentUser.getSessions();
  }

  public void addWorkoutSession(WorkoutSession workoutSession) {
    if (currentUser == null) {
      throw new IllegalStateException("User must be set before attempting to add a session");
    }
    currentUser.addSession(workoutSession);
  }

  public WorkoutSession getSessionByName(String name) {
    return currentUser.getSessions().stream().filter(session -> session.getName().equals(name)).findFirst()
        .orElseThrow(() -> new IllegalArgumentException());
  }

  public void updateWorkoutSession(WorkoutSession workoutSession) {
    if (currentUser == null) {
      throw new IllegalStateException("User must be set before attempting to add a session");
    }
    currentUser.getSessions().stream().filter(session -> session.getName().equals(workoutSession.getName())).findFirst()
        .ifPresentOrElse(existingSession -> {
          existingSession.setType(workoutSession.getType());
          existingSession.setIntensity(workoutSession.getIntensity());
          existingSession.setDurationTime(workoutSession.getDurationTime());
          existingSession.setExerciseList(workoutSession.getExerciseList());
        }, () -> {
          throw new IllegalArgumentException(
              "Workout Session was not found with the name: " + workoutSession.getName());
        });
  }

  public void removeWorkoutSession(WorkoutSession workoutSession) {
    if (currentUser == null) {
      throw new IllegalStateException("User must be set before attempting to remove a session");
    }

    currentUser.removeWorkout(workoutSession);
  }
}
