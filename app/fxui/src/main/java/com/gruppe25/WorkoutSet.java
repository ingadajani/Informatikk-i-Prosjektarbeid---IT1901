package com.gruppe25;

import com.gruppe25.Exercise;

/**
 * WorkoutSet
 *
 */

public class WorkoutSet {

    Exercise exercise;
    int kilosLifted;
    int reps;

    public WorkoutSet(Exercise e, int k, int r){
        this.exercise = e;
        this.kilosLifted = k;
        this.reps = r;
    }

    public int getKilos() {
        return kilosLifted;
    }

    public int getReps() {
        return reps;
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
}
