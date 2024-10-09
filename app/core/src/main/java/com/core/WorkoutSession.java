package com.core;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import com.core.enums.*;

public class WorkoutSession {
    private String name;
    private Type type;
    private Intensity intensity;

    private List<WorkoutSessionExercise> exerciseList = new ArrayList<>();

    public WorkoutSession(
        String name, 
        Type type, 
        Intensity intensity
    ) {
        this.name = name;
        this.type = type;
        this.intensity = intensity;
    }

    public WorkoutSession() {
    }


    // Defensive copy constructor
    public WorkoutSession(WorkoutSession workoutSession) {
        this.name = workoutSession.name;
        this.type = workoutSession.type;
        this.intensity = workoutSession.intensity;
        
        this.exerciseList = new ArrayList<>(workoutSession.exerciseList);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public void setIntensity(Intensity intensity) {
        this.intensity = intensity;
    }

    public void setExerciseList(List<WorkoutSessionExercise> exerciseList) {
        this.exerciseList = exerciseList;
    }

    public void addExerciseToWorkout(WorkoutSessionExercise exercise) {
        exerciseList.add(exercise);
    }

    public void removeExerciseFromWorkout(WorkoutSessionExercise exercise) {
        if (!exerciseList.contains(exercise)) {
            throw new NoSuchElementException("No such element");
        }
        
        exerciseList.remove(exercise);
    }

    public List<WorkoutSessionExercise> getExerciseList() {
        return new ArrayList<>(exerciseList);
    }

    public String getName() {
        return this.name;
    }

    public Type getType() {
        return this.type;
    }

    public Intensity getIntensity() {
        return this.intensity;
    }
}
