package com.core;

import java.util.*;
import com.core.enums.*;

public class WorkoutSession {
    private String name;
    private Type type;
    private Intensity intensity;

    private HashMap<Exercise, ArrayList<WorkoutSet>> workoutSession;
    
    public WorkoutSession(String name, Type type, Intensity intensity){
        this.name = name;
        this.type = type;
        this.intensity = intensity;
        this.workoutSession = new HashMap<Exercise, ArrayList<WorkoutSet>>();
    }

    public void addWorkoutSet(WorkoutSet wset){
        if (workoutSession.isEmpty()||(!this.workoutSession.keySet().contains(wset.getExercise()))){
            ArrayList<WorkoutSet> workoutsets = new ArrayList<>();
            workoutsets.add(wset);
            this.workoutSession.put(wset.getExercise(), workoutsets);
        }else{
            ArrayList<WorkoutSet> ex = this.workoutSession.get(wset.getExercise());
            ex.add(wset);
            workoutSession.put(wset.getExercise(),ex);
        }
    }
    public void removeWorkoutSet(WorkoutSet wset){
        try{
            workoutSession.remove(wset.getExercise());
        }catch (NullPointerException e){
            
        }
    }
    public String getName(){
        return this.name;
    }
    public HashMap<Exercise, ArrayList<WorkoutSet>> getWorkoutSession(){
        return this.workoutSession;
    }
    //Hvis man ønsker å endre noen av øvelsene underveis

    public List<WorkoutSet> getSets(Exercise ex){
        try{
            return  this.workoutSession.get(ex);
        }catch (NullPointerException e){
            throw new NullPointerException();
        }
    }
    public Type getType(){
        return this.type;
    }
    public Intensity getIntensity(){
        return this.intensity;
    }
}
