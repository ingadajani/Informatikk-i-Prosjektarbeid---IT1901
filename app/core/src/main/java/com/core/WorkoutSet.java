package com.core;

/**
 * WorkoutSet
 *
 */

public class WorkoutSet {

    private Exercise exercise;
    private int kilosLifted;
    private int reps;

    public WorkoutSet(Exercise e, int k, int r){
        this.exercise = e;
        this.kilosLifted = k;
        this.reps = r;
    }

    public void changeKg(int newKg){
        this.kilosLifted = newKg;
    }
    public void changeReps(int newReps){
        this.reps = newReps;
    }
    public Exercise getExercise(){
        return this.exercise;
    }

    public int getKilos() {
        return kilosLifted;
    }

    public int getReps() {
        return reps;
    }

    public String getExerciseName(){
        return this.exercise.getName();
    }
}
