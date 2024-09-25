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
    private int userId;
    private String username;
    private String password;
    private String eMail;
    private String fullName;

    // private HashMap<String, WorkoutSession> brukerworkouts;

    @JsonSerialize(using = WorkoutListSerializer.class)
    private WorkoutList workoutList = new WorkoutList(userId);

    @JsonSerialize(using = ExerciseListSerializer.class)
    private ExerciseList exercises = new ExerciseList(userId);

    public User(String username, String password, String fullName, String eMail) {
        this.username = username;
        this.password = password;
        this.eMail = eMail;
        this.fullName = fullName;
        // this.brukerworkouts = new HashMap<>();
    }

    public User(String username, String password){
        this.username = username;
        this.password = password;
        // this.brukerworkouts = new HashMap<>();
    }

    public void setExercises(ExerciseList exercises) {
        this.exercises = exercises;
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
        return this.userId = user_id;  // Øker userId med 1 for hver bruker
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
    
    //hvis man ønsker å endre på noen av øktene
    // public WorkoutSession getSession(String wsessionName){
    //     try{
    //         return this.brukerworkouts.get(wsessionName);
    //     }catch (NullPointerException e){
    //         throw new NullPointerException();
    //     }
    // }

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
        return userId;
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

//username,                     x
//hente sessions,               x
//session-id: date-time, 
//session type,                 x
//get intensity,                x
//get exercises                 x