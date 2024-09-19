package com.core;

/**
 * Bruker
 *
 */

 import java.util.*;

public class User {
    private int userId;
    private String username;
    private String password;
    private String eMail;
    private String fullName;
    private HashMap<String, WorkoutSession> brukerworkouts;
    private ArrayList<Exercise> exercises;

    public User(String username, String password, String fullName, String eMail) {
        this.username = username;
        this.password = password;
        this.eMail = eMail;
        this.fullName = fullName;
        this.brukerworkouts = new HashMap<>();
        this.exercises = new ArrayList<>();
    }

    public User(String username, String password){
        this.username = username;
        this.password = password;
        this.brukerworkouts = new HashMap<>();
        this.exercises = new ArrayList<>();
    }

    public int generateUserId(int user_id){ 
        return this.userId = user_id;  // Øker userId med 1 for hver bruker
    }

    public void addSession(WorkoutSession wsession){
        this.brukerworkouts.put(wsession.getName(), wsession);
    }
    public void removeSession(String wsession){
        try{
            brukerworkouts.remove(wsession);
        }catch (NullPointerException e){

        }
    }
    
    //hvis man ønsker å endre på noen av øktene
    public WorkoutSession getSession(String wsessionName){
        try{
            return this.brukerworkouts.get(wsessionName);
        }catch (NullPointerException e){
            throw new NullPointerException();
        }
    }
    public HashMap<String, WorkoutSession> getSessions(){
        return this.brukerworkouts;
    }

    public int getUserId() {
        return userId;
    }
    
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
    
    public ArrayList<Exercise> getExercises(){
        for (WorkoutSession w : brukerworkouts.values()){
            for (Exercise e : w.getWorkoutSession().keySet()){
                if (!this.exercises.contains(e)){
                    this.exercises.add(e);
                }
            }
        }
        return this.exercises;

    }
}

//username,                     x
//hente sessions,               x
//session-id: date-time, 
//session type,                 x
//get intensity,                x
//get exercises                 x