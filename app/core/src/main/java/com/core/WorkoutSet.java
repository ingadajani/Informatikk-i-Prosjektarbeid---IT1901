package com.core;

/**
 * WorkoutSet Class. A workout set has a setNumber, amount of kilos lifted and the amount of reps.
 */
public class WorkoutSet {

  private int setNumber = 0;
  private int kilosLifted;
  private int reps;

  public WorkoutSet(int kilosLifted, int reps) {
    this.kilosLifted = kilosLifted;
    this.reps = reps;
  }

  public WorkoutSet() {}

  public void setSetNumber(int setNumber) {
    this.setNumber = setNumber;
  }

  public void setKilosLifted(int kilosLifted) {
    this.kilosLifted = kilosLifted;
  }

  public void setReps(int reps) {
    this.reps = reps;
  }

  public void changeKg(int newKg) {
    this.kilosLifted = newKg;
  }

  public void changeReps(int newReps) {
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
