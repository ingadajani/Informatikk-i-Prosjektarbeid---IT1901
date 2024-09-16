package main.java.com.gruppe25;

import com.gruppe25.Exercise;

public class WorkoutSession {
    String name;
    enum typeEnum {CARDIO, STYRKE};
    enum intensEnum {LAV, MIDDELS, HØY}
    typeEnum type;
    intensEnum intensitet;

    Map<Exercise, List<WorkoutSet>> workoutSession;
    
    public WorkoutSession(String n, typeEnum t, intensEnum i){
        this.name = n;
        this.type = t;
        this.intens = i;
    }

    public void addWorkoutSet(WorkoutSet wset){
        this.workoutSession[wset.getExercise()] = wset;
    }
    public void removeWorkoutSet(WorkoutSet wset){
        try{
            workoutSession.remove(wset);
        }catch (NullPointerException e){
            
        }
    }
    public String getName(){
        return this.name;
    }
    
    //Hvis man ønsker å endre noen av øvelsene underveis

    public WorkoutSet getSet(Exercise ex){
        try{
            return this.workoutSession.get(ex);
        }catch (NullPointerException e){

        }
    }
}
