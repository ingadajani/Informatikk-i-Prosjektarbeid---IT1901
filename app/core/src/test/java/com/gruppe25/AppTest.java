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

        this.wsession = new WorkoutSession("Styrketrening", Type.STYRKE, Intens.MIDDELS);

        this.wsession.addWorkoutSet(wset1);
        this.wsession.addWorkoutSet(wset2);

        bruker.addSession(this.wsession);
    }

    @Test
    public void Brukertest(){
        assertTrue(this.bruker.getName().equals("Inga Dajani"));
        assertTrue(this.bruker.getSession("Styrketrening").equals(this.wsession));

        this.bruker.removeSession("Styrketrening");

        assertTrue(this.bruker.getSessions().isEmpty());

        WorkoutSession cardio = new WorkoutSession("Cardio", Type.CARDIO, Intens.HØY);
        Exercise loping = new Exercise("Løpe",Purpose.KONDISJON , Mechanics.COMPOUND, Kraft.PUSH);
        WorkoutSet intervaller = new WorkoutSet(loping, 0, 10);
        
        this.bruker.addSession(cardio);
        this.bruker.getSession("Cardio").addWorkoutSet(intervaller);

        assertTrue(!this.bruker.getSessions().isEmpty());
        assertTrue(this.bruker.getSession("Cardio").equals(cardio));
        
        assertTrue(this.bruker.getSession("Cardio").getSets(loping).contains(intervaller));
    }
}
