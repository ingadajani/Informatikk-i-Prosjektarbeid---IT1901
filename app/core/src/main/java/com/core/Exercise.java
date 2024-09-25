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


    public Exercise(String name, Purpose purpose, Mechanics mechanics, Force force){
        this.name = name;
        this.purpose = purpose;
        this.mechanics = mechanics;
        this.force = force;
    }

    public String getName() {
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
