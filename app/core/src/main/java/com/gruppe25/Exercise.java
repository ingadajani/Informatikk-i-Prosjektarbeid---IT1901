package com.gruppe25;

/**
 * Exercise
 *
 */

public class Exercise {
    enum purposeEnum {BEIN, ARMER, MAGE, BRYST};
    enum mechanicsEnum {COMPOUND, ISOLERENDE};
    enum kraftEnum {PUSH, PULL};

    String name;
    purposeEnum purpose;
    mechanicsEnum mechanics;
    kraftEnum kraft;


    public Exercise(String n, purposeEnum p, mechanicsEnum m, kraftEnum k){
        this.name = n;
        this.purpose = p;
        this.mechanics = m;
        this.kraft = k;
    }
}
