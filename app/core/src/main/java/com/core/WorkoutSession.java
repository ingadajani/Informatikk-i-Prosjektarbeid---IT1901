package com.core;

import java.util.*;
import com.core.enums.*;

public class WorkoutSession {
    private String name;
    private Type type;
    private Intensity intensity;

    private WorkoutExerciseList exerciseList = new WorkoutExerciseList();
    
    public WorkoutSession(String name, Type type, Intensity intensity){
        this.name = name;
        this.type = type;
        this.intensity = intensity;
    }

    public void addExerciseToWorkout(WorkoutSessionExercise exercise) {
        exerciseList.addExercise(exercise);
    }

    public void removeExerciseFromWorkout(WorkoutSessionExercise exercise) {
        exerciseList.removeExercise(exercise);
    }

    public WorkoutExerciseList getExerciseList() {
        return exerciseList;
    }

    public String getName(){
        return this.name;
    }

    public Type getType(){
        return this.type;
    }
    public Intensity getIntensity(){
        return this.intensity;
    }
}
