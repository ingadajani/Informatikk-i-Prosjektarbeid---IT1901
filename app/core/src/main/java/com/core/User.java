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
    private int userID;
    private String username;
    private String password;
    private String eMail;
    private String fullName;

    // private HashMap<String, WorkoutSession> brukerworkouts;

    @JsonSerialize(using = WorkoutListSerializer.class)
    private WorkoutList workoutList = new WorkoutList(userID);

    @JsonSerialize(using = ExerciseListSerializer.class)
    private ExerciseList exercises = new ExerciseList(userID);

    public User(String username, String password, String fullName, String eMail) {
        this.username = username;
        this.password = password;
        this.eMail = eMail;
        this.fullName = fullName;
        // this.brukerworkouts = new HashMap<>();
    }

    public User(){
        userID = 0;
        username = "";
        password = "";
        eMail = "";
        fullName = "";
    }

    public void setExercises(ExerciseList exercises) {
        this.exercises = exercises;
    }

    public void setUserID(int userID) {
        this.userID = userID;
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
     *  void addExercise is a method that adds Exercise objects to
     *  a list.
     * 
     *  @param exercise is an exercise object
     *  
     */

    public void addExercise(Exercise exercise) throws IllegalArgumentException {

        if (exercises.contains(exercise)) {
            throw new IllegalArgumentException("This exercise already exists in the User database");
        }

        exercises.addExercise(exercise);
    }

    /**
     * 
     * @param user_id
     * @return
     */

    public int generateUserId(int user_id){ 
        return this.userID = user_id;  // Øker userId med 1 for hver bruker
    }

    /**
     * 
     * @param wsession
     */

    public void addSession(WorkoutSession wsession){
        workoutList.addWorkout(wsession);
    }

    /**
     * 
     * @param wsession
     */

    public void removeWorkout(WorkoutSession wsession){
        workoutList.removeWorkout(wsession);
    }

    /**
     * 
     * @return
     */

    public List<WorkoutSession> getSessions(){
        return workoutList.getSessions();
    }

    /**
     * 
     * @return int userID
     */

    public int getUserId() {
        return userID;
    }

    /**
     * 
     * @return String username
     */
    
    public String getUsername(){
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
    
    public ExerciseList getExercises(){
        return exercises;
    }
}