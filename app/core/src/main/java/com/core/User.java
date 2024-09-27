package com.core;

/**
 * Bruker
 *
 */

import java.util.*;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.json.internal.ExerciseListSerializer;
import com.json.internal.WorkoutListSerializer;

public class User {
    private String username;
    private String password;
    private String eMail;
    private String fullName;

    @JsonSerialize(using = WorkoutListSerializer.class)
    private WorkoutList workoutList = new WorkoutList();

    @JsonSerialize(using = ExerciseListSerializer.class)
    private ExerciseList exerciseDatabase = new ExerciseList();

    public User(String username, String password, String fullName, String eMail) {
        this.username = username;
        this.password = password;
        this.eMail = eMail;
        this.fullName = fullName;
    }

    public User() {
    }

    public void setExercises(ExerciseList exerciseDatabase) {
        this.exerciseDatabase = exerciseDatabase;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        if (!PasswordValidation.validatePassword(password)) {
            throw new IllegalArgumentException("Invalid password");
        }

        this.password = password;
    }

    public void setEMail(String eMail) {
        this.eMail = eMail;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * void addExercise is a method that adds Exercise objects to
     * a list.
     * 
     * @param exercise is an exercise object
     * 
     */

    public void addExercise(Exercise exercise) throws IllegalArgumentException {

        if (exerciseDatabase.contains(exercise)) {
            throw new IllegalArgumentException("This exercise already exists in the User database");
        }

        exerciseDatabase.addExercise(exercise);
    }

    /**
     * 
     * @param wsession
     */

    public void addSession(WorkoutSession wsession) {
        workoutList.addWorkout(wsession);
    }

    /**
     * Removes a workoutsession from the user's workout list
     * 
     * @param wsession
     */

    public void removeWorkout(WorkoutSession wsession) {
        workoutList.removeWorkout(wsession);
    }

    public List<WorkoutSession> getSessions() {
        return workoutList.getSessions();
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return eMail;
    }

    public String getFullName() {
        return fullName;
    }

    public ExerciseList getExercises() {
        return exerciseDatabase;
    }
}