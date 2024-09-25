// package com.core;

// import org.junit.Test;
// import org.junit.Before;
// import com.core.enums.*;

// import static org.junit.Assert.assertTrue;


// public class UserTest {

//     User user;
//     WorkoutSession wsession;

//     @Before
//     public void start() {
//         // Initialize a user
//         this.user = new User("IngaDaj", "passord123", "Inga Dajani", "ingada@gmail.com");

//         // Initialize exercises
//         Exercise exercise1 = new Exercise("Pushups", Purpose.ARMS, Mechanics.COMPOUND, Force.PUSH);
//         Exercise exercise2 = new Exercise("Situps", Purpose.ABDOMINALS, Mechanics.COMPOUND, Force.PULL);

//         // Create workout sets with exercises
//         WorkoutSet wset1 = new WorkoutSet(60, 10);
//         WorkoutSet wset2 = new WorkoutSet(30, 15);

//         // Initialize workout session
//         this.wsession = new WorkoutSession("Styrketrening", Type.STRENGTH, Intensity.MEDIUM);

//         // Add workout sets to the session
//         // this.wsession.addWorkoutSet(wset1);
//         // this.wsession.addWorkoutSet(wset2);

//         // Add session to user
//         this.user.addSession(this.wsession);
//     }

//     @Test
//     public void Usertest() {
//         // Verify the username and workout session
//         assertTrue(this.user.getUsername().equals("IngaDaj"));
//         // assertTrue(this.user.getSession("Styrketrening").equals(this.wsession));

//         // Remove the session and verify it was removed
//         // this.user.removeSession("Styrketrening");
//         assertTrue(this.user.getSessions().isEmpty());

//         // Add a new session and verify it is added correctly
//         WorkoutSession cardio = new WorkoutSession("Cardio", Type.CARDIO, Intensity.HIGH);
//         Exercise loping = new Exercise("Løpe", Purpose.STAMINA, Mechanics.COMPOUND, Force.PUSH);
//         WorkoutSet intervaller = new WorkoutSet(0, 10);
//         this.user.addSession(cardio);
//         // this.user.getSession("Cardio").addWorkoutSet(intervaller);

//         // Verify that the new session and workout set are added
//         assertTrue(!this.user.getSessions().isEmpty());
//         // assertTrue(this.user.getSession("Cardio").equals(cardio));
//         // assertTrue(this.user.getSession("Cardio").getSets(loping).contains(intervaller));
//     }
// }
