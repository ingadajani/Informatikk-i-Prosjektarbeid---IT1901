package com.gruppe25;

/**
 * Exercise
 *
 */

public class Exercise {
   
    String name;
    Purpose purpose;
    Mechanics mechanics;
    Kraft kraft;


    public Exercise(String n, Purpose p, Mechanics m, Kraft k){
        this.name = n;
        this.purpose = p;
        this.mechanics = m;
        this.kraft = k;
    }
}

