package com.core;

import org.junit.Before;
import org.junit.Test;

import com.core.User;
import com.core.Exercise;
import com.core.enums.*;
import com.core.WorkoutSession;
import com.core.WorkoutSet;
import com.core.enums.Purpose;

import static org.junit.Assert.assertTrue;

/**
 * Unit test for simple App.
 */
public class AppTest {
    /**
     * Rigorous Test :-)
     */
    User bruker;
    WorkoutSet wset;
    WorkoutSession wsession;


    @Before
    public void start(){
        this.bruker = new User(1,"IngaDaj", "passord123","Inga Dajani","ingada@gmail.com");

        Exercise exercise1 = new Exercise("Pushups", Purpose.ARMS, Mechanics.COMPOUND, Force.PUSH);
        Exercise exercise2 = new Exercise("Situps", Purpose.ABDOMINALS, Mechanics.COMPOUND, Force.PULL);

        WorkoutSet wset1 = new WorkoutSet(exercise1, 60, 10);
        WorkoutSet wset2 = new WorkoutSet(exercise2, 30, 15);

        this.wsession = new WorkoutSession("Styrketrening", Type.STRENGTH, Intensity.MEDIUM);

        this.wsession.addWorkoutSet(wset1);
        this.wsession.addWorkoutSet(wset2);

        bruker.addSession(this.wsession);
    }

    @Test
    public void Brukertest(){
        assertTrue(this.bruker.getUsername().equals("Inga Dajani"));
        assertTrue(this.bruker.getSession("Styrketrening").equals(this.wsession));

        this.bruker.removeSession("Styrketrening");

        assertTrue(this.bruker.getSessions().isEmpty());

        WorkoutSession cardio = new WorkoutSession("Cardio", Type.CARDIO, Intensity.HIGH);
        Exercise loping = new Exercise("Løpe",Purpose.STAMINA , Mechanics.COMPOUND, Force.PUSH);
        WorkoutSet intervaller = new WorkoutSet(loping, 0, 10);
        
        this.bruker.addSession(cardio);
        this.bruker.getSession("Cardio").addWorkoutSet(intervaller);

        assertTrue(!this.bruker.getSessions().isEmpty());
        assertTrue(this.bruker.getSession("Cardio").equals(cardio));
        
        assertTrue(this.bruker.getSession("Cardio").getSets(loping).contains(intervaller));
    }
}
