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
    User user;
    WorkoutSet wset1, wset2;
    WorkoutSession wsession;

    @Before
<<<<<<< HEAD
    public void start(){
        this.bruker = new User("1", "Inga Dajani", "passord123");
=======
    public void start() {
        this.user = new User(1, "IngaDaj", "passord123", "Inga Dajani", "ingada@gmail.com");
>>>>>>> 7008d5f9cdc2b6f0bf67db356b34f5edf34f6f98

        Exercise exercise1 = new Exercise("Pushups", Purpose.ARMS, Mechanics.COMPOUND, Force.PUSH);
        Exercise exercise2 = new Exercise("Situps", Purpose.ABDOMINALS, Mechanics.COMPOUND, Force.PULL);

        wset1 = new WorkoutSet(exercise1, 60, 10);
        wset2 = new WorkoutSet(exercise2, 30, 15);

        this.wsession = new WorkoutSession("Styrketrening", Type.STRENGTH, Intensity.MEDIUM);

        this.wsession.addWorkoutSet(wset1);
        this.wsession.addWorkoutSet(wset2);

        user.addSession(this.wsession);
    }

    @Test
    public void Usertest() {
        assertTrue(this.user.getUsername().equals("IngaDaj"));
        assertTrue(this.user.getSession("Styrketrening").equals(this.wsession));

        this.user.removeSession("Styrketrening");

        assertTrue(this.user.getSessions().isEmpty());

        WorkoutSession cardio = new WorkoutSession("Cardio", Type.CARDIO, Intensity.HIGH);
        Exercise loping = new Exercise("Løpe", Purpose.STAMINA, Mechanics.COMPOUND, Force.PUSH);
        WorkoutSet intervaller = new WorkoutSet(loping, 0, 10);
        
        this.user.addSession(cardio);
        this.user.getSession("Cardio").addWorkoutSet(intervaller);

        assertTrue(!this.user.getSessions().isEmpty());
        assertTrue(this.user.getSession("Cardio").equals(cardio));
        assertTrue(this.user.getSession("Cardio").getSets(loping).contains(intervaller));
    }
}
