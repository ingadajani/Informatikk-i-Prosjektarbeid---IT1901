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

  // private final Map<String, List<WorkoutSession>> userSessions = new ConcurrentHashMap<>();

  // // Get all sessions for a user
  // public List<WorkoutSession> getAllSessions(String username) {
  // return userSessions.getOrDefault(username, new ArrayList<>());
  // }

  // // Get a session by name
  // public WorkoutSession getSessionByName(String username, String sessionName) {
  // List<WorkoutSession> sessions = userSessions.get(username);
  // if (sessions != null) {
  // for (WorkoutSession session : sessions) {
  // if (session.getName().equals(sessionName)) {
  // return session;
  // }
  // }
  // }
  // return null;
  // }

  // // Add a new session
  // public boolean addSession(String username, WorkoutSession session) {
  // userSessions.putIfAbsent(username, new ArrayList<>());
  // List<WorkoutSession> sessions = userSessions.get(username);

  // for (WorkoutSession existingSession : sessions) {
  // if (existingSession.getName().equals(session.getName())) {
  // return false; // Duplicate session name ??? Mulig denne kan lage feil, sjekker om navnet på en
  // økt er lik
  // }
  // }

  // sessions.add(session);
  // return true;
  // }

  // // Update a session
  // public boolean updateSession(String username, String sessionName, WorkoutSession updatedSession)
  // {
  // List<WorkoutSession> sessions = userSessions.get(username);
  // if (sessions != null) {
  // for (int i = 0; i < sessions.size(); i++) {
  // if (sessions.get(i).getName().equals(sessionName)) {
  // sessions.set(i, updatedSession);
  // return true;
  // }
  // }
  // }
  // return false; // Session not found
  // }

  // // Delete a session
  // public boolean deleteSession(String username, String sessionName) {
  // List<WorkoutSession> sessions = userSessions.get(username);
  // if (sessions != null) {
  // return sessions.removeIf(s -> s.getName().equals(sessionName));
  // }
  // return false; // User or session not found
  // }
}
