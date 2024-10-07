package com.core;

import com.core.enums.Force;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;

/**
 * Exercise
 *
 */

public class Exercise {

    private String exerciseName;
    private Purpose purpose;
    private Mechanics mechanics;
    private Force force;

    public Exercise(
        String exerciseName, 
        Purpose purpose, 
        Mechanics mechanics, 
        Force force
    ) {
        this.exerciseName = exerciseName;
        this.purpose = purpose;
        this.mechanics = mechanics;
        this.force = force;
    }

    public Exercise() {
    }

    public void setExerciseName(String exerciseName) {
        this.exerciseName = exerciseName;
    }

    public void setPurpose(Purpose purpose) {
        this.purpose = purpose;
    }

    public void setMechanics(Mechanics mechanics) {
        this.mechanics = mechanics;
    }

    public void setForce(Force force) {
        this.force = force;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public String getMuscle() {
        return purpose.name();
    }

    public Purpose getPurpose() {
        return purpose;
    }

    public Mechanics getMechanics() {
        return mechanics;
    }

    public Force getForce() {
        return force;
    }

}
