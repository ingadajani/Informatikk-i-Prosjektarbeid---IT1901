package com.gruppe25;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertTrue;

/**
 * Unit test for simple App.
 */
public class AppTest {
    /**
     * Rigorous Test :-)
     */
    Bruker bruker;
    WorkoutSet wset;
    WorkoutSession wsession;


    @Before
    public void start(){
        this.bruker = new Bruker("Inga Dajani", "passord123");

        Exercise exercise1 = new Exercise("Pushups", Purpose.ARMER, Mechanics.COMPOUND, Kraft.PUSH);
        Exercise exercise2 = new Exercise("Situps", Purpose.MAGE, Mechanics.COMPOUND, Kraft.PULL);

        WorkoutSet wset1 = new WorkoutSet(exercise1, 60, 10);
        WorkoutSet wset2 = new WorkoutSet(exercise2, 30, 15);

        WorkoutSession wsession1 = new WorkoutSession("Styrketrening", Type.STYRKE, Intens.MIDDELS);

        wsession1.addWorkoutSet(wset1);
        wsession1.addWorkoutSet(wset2);

        bruker.addSession(wsession1);
    }

    @Test
    public void konstruktør(){
        assertTrue( this.bruker.getName().equals("Inga Dajani") );
    }
}
