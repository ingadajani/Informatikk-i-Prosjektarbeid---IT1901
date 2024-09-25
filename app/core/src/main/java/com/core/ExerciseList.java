package com.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import com.core.enums.Force;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;

public class ExerciseList implements Iterable<Exercise> {
    
    private List<Exercise> exerciseList;

    public ExerciseList(int userID) {
        exerciseList = fetchExercisesFromDatabase(userID);
    }

    public ExerciseList() {
        exerciseList = new ArrayList<>();
    }

    @Override
    public Iterator<Exercise> iterator() {
        return new Iterator<Exercise>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < exerciseList.size();
            }

            @Override
            public Exercise next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException("No more elements to iterate");
                }
                return exerciseList.get(currentIndex++);
            }
        };
    }

    public void addExercise(Exercise exercise) {
        exerciseList.add(exercise);
    }

    public void removeExercise(Exercise exercise) {
        if (!exerciseList.contains(exercise)) {
            throw new NoSuchElementException("No such element");
        }

        exerciseList.remove(exercise);
    }

    public List<Exercise> getExercises() {
        return new ArrayList<>(exerciseList);
    }

    public boolean contains(Exercise exercise) {
        return exerciseList.contains(exercise);
    }

    private List<Exercise> fetchExercisesFromDatabase(int userId) {

        List<Exercise> exercises = new ArrayList<>();
        
        Exercise exercise1 = new Exercise("Bench Press", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH);
        Exercise exercise2 = new Exercise("Incline Bench Press", Purpose.CHEST, Mechanics.COMPOUND, Force.PUSH);
        Exercise exercise3 = new Exercise("Sqaut", Purpose.LEGS, Mechanics.COMPOUND, Force.PUSH);

        exercises.add(exercise1);
        exercises.add(exercise2);
        exercises.add(exercise3);
        
        return exercises;
    }
}
