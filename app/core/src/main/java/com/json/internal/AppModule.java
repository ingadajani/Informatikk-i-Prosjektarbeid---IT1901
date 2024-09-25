package com.json.internal;

import java.io.IOException;
import com.core.Exercise;
import com.core.ExerciseList;
import com.core.User;
import com.core.UserManager;
import com.core.WorkoutList;
import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;
import com.core.WorkoutSet;
import com.core.enums.Intensity;
import com.core.enums.Type;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

public class AppModule extends SimpleModule {
    private static final String NAME = "AppModule";
    private static final VersionUtil VERSION_UTIL = new VersionUtil() {};
  
    public AppModule() {
      super(NAME, VERSION_UTIL.version());

      addSerializer(UserManager.class, new UserManagerSerializer());

      addSerializer(User.class, new UserSerializer());

      addSerializer(Exercise.class, new ExerciseSerializer());

      addSerializer(ExerciseList.class, new ExerciseListSerializer());

      addSerializer(WorkoutSession.class, new WorkoutSessionSerializer());

      addSerializer(WorkoutList.class, new WorkoutListSerializer());

      addSerializer(WorkoutSet.class, new WorkoutSetSerializer());
      
      addSerializer(WorkoutSessionExercise.class, new WorkoutSessionExerciseSerializer());
    }

    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new AppModule());
        User user1 = new User("chripaul", "Voff123!", "christoffer p", "chris@gmail.com");
        UserManager userManager = UserManager.getUserManager(null);
        ExerciseList list = new ExerciseList(1);
        user1.setExercises(list);

        WorkoutSession session1 = new WorkoutSession("Early Morning Workout", Type.STRENGTH, Intensity.HIGH);
        WorkoutSet workoutSet = new WorkoutSet(100, 10);
        WorkoutSet workoutSet2 = new WorkoutSet(90, 8);
        WorkoutSessionExercise exercise1 = new WorkoutSessionExercise(list.getExercises().get(1).getName());
        exercise1.addWorkoutSet(workoutSet);
        exercise1.addWorkoutSet(workoutSet2);

        WorkoutSession session2 = new WorkoutSession("Late Workout", Type.STRENGTH, Intensity.HIGH);
        WorkoutSet workoutSet3 = new WorkoutSet(100, 5);
        WorkoutSessionExercise exercise2 = new WorkoutSessionExercise(list.getExercises().get(0).getName());
        exercise2.addWorkoutSet(workoutSet3);

        session2.addExerciseToWorkout(exercise2);
        session1.addExerciseToWorkout(exercise1);

        user1.addSession(session1);
        user1.addSession(session2);

        try {
            userManager.addUser(user1);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(userManager));
        } catch (JsonProcessingException e) {
           e.printStackTrace();
        }
    }
  }
