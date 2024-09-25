package com.core;

/**
 * WorkoutSet
 *
 */

public class WorkoutSet {

    private int setNumber = 1;
    private int kilosLifted;
    private int reps;

    public WorkoutSet(int kilosLifted, int reps){
        this.kilosLifted = kilosLifted;
        this.reps = reps;
    }

    public void changeKg(int newKg){
        this.kilosLifted = newKg;
    }

    public void changeReps(int newReps){
        this.reps = newReps;
    }

    public int getKilos() {
        return kilosLifted;
    }

    public int getReps() {
        return reps;
    }

    public int getSetNumber() {
        return setNumber;
    }
}
