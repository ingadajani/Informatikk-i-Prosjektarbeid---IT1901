package com.core;

public interface WorkoutListener {
    void onWorkoutSessionChanged(WorkoutSession session);
    void onWorkoutSetChanged(WorkoutSet workoutSet);
    void onExerciseChanged(Exercise exercise);
}
