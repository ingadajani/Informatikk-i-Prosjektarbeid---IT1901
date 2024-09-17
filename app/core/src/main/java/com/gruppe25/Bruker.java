package com.gruppe25;

/**
 * Bruker
 *
 */

 import java.util.*;

public class Bruker {
    String name;
    String password;
    HashMap<String, WorkoutSession> brukerworkouts;

    public Bruker(String n, String p){
        this.name = n;
        this.password = p;
        this.brukerworkouts = new HashMap<>();
    }
    public void addSession(WorkoutSession wsession){
        this.brukerworkouts.put(wsession.getName(), wsession);
    }
    public void removeSession(WorkoutSession wsession){
        try{
            brukerworkouts.remove(wsession.getName());
        }catch (NullPointerException e){

        }
    }
    
    //hvis man ønsker å endre på noen av øktene
    public WorkoutSession getSession(WorkoutSession wsession){
        try{
            return this.brukerworkouts.get(wsession.getName());
        }catch (NullPointerException e){
            throw new NullPointerException();
        }
    }
    public String getName(){
        return this.name;
    }
}
