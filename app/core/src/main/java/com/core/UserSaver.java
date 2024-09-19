package com.core;

import java.io.IOException;
import java.util.List;

public interface UserSaver {
    void saveUser(User user) throws IOException;
    List<User> loadAllUsers() throws IOException;
    void saveWorkoutSession(WorkoutSession session, int userId) throws IOException;
    void saveExercise(Exercise exercise, int sessionId) throws IOException;
    void saveWorkoutSet(WorkoutSet set, int exerciseId) throws IOException;
    List<String> loadSessionsForUser(int userId) throws IOException;
    List<String> loadExercisesForSession(int sessionId) throws IOException;
    List<String> loadWorkoutSetsForExercise(int exerciseId) throws IOException;
}
