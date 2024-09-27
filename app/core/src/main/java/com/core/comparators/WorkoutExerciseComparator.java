package com.core.comparators;

import java.util.Comparator;

import com.core.WorkoutSessionExercise;

public class WorkoutExerciseComparator implements Comparator<WorkoutSessionExercise> {

    @Override
    public int compare(WorkoutSessionExercise o1, WorkoutSessionExercise o2) {
        return o1.getExerciseName().compareTo(o2.getExerciseName());
    }
    
}
