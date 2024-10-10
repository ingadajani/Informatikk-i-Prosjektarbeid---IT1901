package com.core;

/**
 * Bruker
 *
 */

import java.util.ArrayList;
import java.util.List;

import com.core.comparators.ExerciseComparator;
import com.core.comparators.WorkoutSessionComparator;

public class User {
    private String username;
    private String password;
    private String eMail;
    private String fullName;

    private List<WorkoutSession> workoutList = new ArrayList<>();

    private List<Exercise> exerciseDatabase = new ArrayList<>();

    public User(
        String username, 
        String password, 
        String fullName, 
        String eMail, 
        List<Exercise> exerciseDatabase
    ) {
        this.username = username;
        this.password = password;
        this.eMail = eMail;
        this.fullName = fullName;
        this.exerciseDatabase = exerciseDatabase;
    }

    public User() {
    }

    public User(User user) {
        this.username = user.username;
        this.password = user.password;
        this.eMail = user.eMail;
        this.fullName = user.fullName;
        this.workoutList = new ArrayList<WorkoutSession>(user.workoutList);
        this.exerciseDatabase = new ArrayList<Exercise>(user.exerciseDatabase);
    }

    public void setExercises(List<Exercise> exerciseDatabase) {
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
     * Method that adds exercises to a users exercise database.
     * 
     * @param exercise is an exercise object
     * @throws IllegalArgumentException if the exercise already exists in the database
     * 
     */

    public void addExercise(Exercise exercise) throws IllegalArgumentException {
        ExerciseComparator comparator = new ExerciseComparator();

        for (Exercise existingExercise : exerciseDatabase) {
            if (comparator.compare(existingExercise, exercise) == 0) {
                throw new IllegalArgumentException("Exercise already exists in the database");
            }
        }

        exerciseDatabase.add(exercise);
    }

    /**
     * Method that adds Workout Sessions to the users database
     * 
     * @param wsession
     * @throws IllegalArgumentException if an existing workout session has the same name
     */

    public void addSession(WorkoutSession wsession) throws IllegalArgumentException {
        WorkoutSessionComparator comparator = new WorkoutSessionComparator();

        for (WorkoutSession session : workoutList) {
            if (comparator.compare(session, wsession) == 0) {
                throw new IllegalArgumentException("Workout Sessions can not have the same name");
            }
        }

        workoutList.add(wsession);
    }

    public void setWorkoutList(List<WorkoutSession> workoutList) {
        this.workoutList = workoutList;
    }

    /**
     * Removes a workoutsession from the user's workout list
     * 
     * @param wsession
     */

    public void removeWorkout(WorkoutSession wsession) {
        workoutList.remove(wsession);
    }

    public List<WorkoutSession> getSessions() {
        return new ArrayList<WorkoutSession>(workoutList);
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

    public List<Exercise> getExerciseDatabase() {
        return new ArrayList<>(exerciseDatabase);
    }

    @Override
    public String toString() {
        return username;
    }
}