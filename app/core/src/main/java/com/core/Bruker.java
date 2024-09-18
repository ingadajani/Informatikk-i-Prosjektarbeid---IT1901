package com.core;

/**
 * Bruker
 *
 */

 import java.util.*;

public class Bruker {
    private String name;
    private String password;
    private HashMap<String, WorkoutSession> brukerworkouts;

    public Bruker(String n, String p){
        this.name = n;
        this.password = p;
        this.brukerworkouts = new HashMap<>();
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
    public String getName(){
        return this.name;
    }
}
