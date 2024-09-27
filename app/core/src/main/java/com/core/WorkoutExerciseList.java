package com.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class WorkoutExerciseList implements Iterable<WorkoutSessionExercise> {
    
    private List<WorkoutSessionExercise> exerciseList;

    public WorkoutExerciseList() {
        exerciseList = new ArrayList<>();
    }

    @Override
    public Iterator<WorkoutSessionExercise> iterator() {
        return new Iterator<WorkoutSessionExercise>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < exerciseList.size();
            }

            @Override
            public WorkoutSessionExercise next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException("No more elements to iterate");
                }
                return exerciseList.get(currentIndex++);
            }
        };
    }

    public void addExercise(WorkoutSessionExercise exercise) {
        exerciseList.add(exercise);
    }

    public void removeExercise(WorkoutSessionExercise exercise) {
        if (!exerciseList.contains(exercise)) {
            throw new NoSuchElementException("No such element");
        }

        exerciseList.remove(exercise);
    }

    public List<WorkoutSessionExercise> getExercises() {
        return new ArrayList<>(exerciseList);
    }

    public boolean contains(WorkoutSessionExercise exercise) {
        return exerciseList.contains(exercise);
    }

    public void setWorkoutExerciseList(List<WorkoutSessionExercise> exerciseList) {
        this.exerciseList = exerciseList;
    }
}
