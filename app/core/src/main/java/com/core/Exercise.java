package com.core;

import com.core.enums.*;

/**
 * Exercise
 *
 */

public class Exercise {

    private String name;
    private Purpose purpose;
    private Mechanics mechanics;
    private Force force;

    public Exercise(String name, Purpose purpose, Mechanics mechanics, Force force) {
        this.name = name;
        this.purpose = purpose;
        this.mechanics = mechanics;
        this.force = force;
    }

    public Exercise() {
    }

    public void setExerciseName(String name) {
        this.name = name;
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
        return name;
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
