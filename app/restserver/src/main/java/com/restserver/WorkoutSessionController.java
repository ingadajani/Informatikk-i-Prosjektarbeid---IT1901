package com.restserver;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.core.User;
import com.core.WorkoutSession;

@RestController
@RequestMapping("api/users/{username}/workoutSessions")
public class WorkoutSessionController {

  @Autowired
  private WorkoutSessionService workoutSessionService;

  @Autowired
  private UserService userService;

  @PostMapping
  public ResponseEntity<WorkoutSession> addWorkoutSession(@PathVariable String username,
      @RequestBody WorkoutSession workoutSession) {
    User user = userService.getUserByUsername(username);
    workoutSessionService.setCurrentUser(user);
    workoutSessionService.addWorkoutSession(workoutSession);
    userService.autoSaveUserManager();
    return new ResponseEntity<>(workoutSession, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<WorkoutSession>> getAllSessions(@PathVariable String username) {
    User user = userService.getUserByUsername(username);
    workoutSessionService.setCurrentUser(user);
    List<WorkoutSession> sessions = workoutSessionService.getAllSessions();
    return new ResponseEntity<>(sessions, HttpStatus.OK);
  }

  @GetMapping("/{name}")
  public ResponseEntity<WorkoutSession> getSessionByName(@PathVariable String username, @PathVariable String name) {
    User user = userService.getUserByUsername(username);
    workoutSessionService.setCurrentUser(user);
    WorkoutSession session = workoutSessionService.getSessionByName(name);
    return new ResponseEntity<>(session, HttpStatus.OK);
  }

  @PutMapping("/{name}")
  public ResponseEntity<WorkoutSession> updateSession(@PathVariable String username, @PathVariable String name,
      @RequestBody WorkoutSession workoutSession) {
    User user = userService.getUserByUsername(username);
    workoutSessionService.setCurrentUser(user);
    workoutSessionService.updateWorkoutSession(workoutSession);
    userService.autoSaveUserManager();
    return new ResponseEntity<>(workoutSession, HttpStatus.OK);
  }

  // @Autowired
  // private WorkoutSessionService workoutSessionService;

  // // Get all WO-sessions of a user
  // @GetMapping
  // public ResponseEntity<List<WorkoutSession>> getAllSessions(@PathVariable String username) {
  // List<WorkoutSession> sessions = workoutSessionService.getAllSessions(username);
  // return ResponseEntity.ok(sessions);
  // }

  // // Get a WO-Session by name
  // @GetMapping("/{sessionName}")
  // public ResponseEntity<WorkoutSession> getSessionByName(@PathVariable String username,
  // @PathVariable String sessionName) {
  // WorkoutSession session = workoutSessionService.getSessionByName(username, sessionName);
  // if (session == null) {
  // return ResponseEntity.notFound().build();
  // }
  // return ResponseEntity.ok(session);
  // }

  // // Add a new session
  // @PostMapping
  // public ResponseEntity<WorkoutSession> addSession(@PathVariable String username, @RequestBody
  // WorkoutSession session) {
  // boolean added = workoutSessionService.addSession(username, session);
  // if (added) {
  // return ResponseEntity.status(HttpStatus.CREATED).body(session);
  // } else {
  // return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
  // }
  // }

  // // Update a session
  // @PutMapping("/{sessionName}")
  // public ResponseEntity<WorkoutSession> updateSession(@PathVariable String username, @PathVariable
  // String sessionName,
  // @RequestBody WorkoutSession updatedSession) {

  // boolean updated = workoutSessionService.updateSession(username, sessionName, updatedSession);
  // if (updated) {
  // return ResponseEntity.ok(updatedSession);
  // } else {
  // return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
  // }
  // }

  // // Delete a session
  // @DeleteMapping("/{sessionName}")
  // public ResponseEntity<Void> deleteSession(@PathVariable String username, @PathVariable String
  // sessionName) {

  // boolean deleted = workoutSessionService.deleteSession(username, sessionName);
  // if (deleted) {
  // return ResponseEntity.noContent().build();
  // } else {
  // return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
  // }
  // }
}
