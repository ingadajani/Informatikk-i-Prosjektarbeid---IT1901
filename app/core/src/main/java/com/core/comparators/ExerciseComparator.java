package com.core.comparators;

import java.util.Comparator;

import com.core.Exercise;

public class ExerciseComparator implements Comparator<Exercise> {

    @Override
    public int compare(Exercise o1, Exercise o2) {
        return o1.getExerciseName().compareTo(o2.getExerciseName());
    }
    
}
