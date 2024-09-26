package com.core;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.json.internal.WorkoutSetSerializer;

public class WorkoutSessionExercise {
    
    private String exerciseName;

    @JsonSerialize(using = WorkoutSetSerializer.class)
    private List<WorkoutSet> workoutSets = new ArrayList<>();

    public WorkoutSessionExercise(String exerciseName) {
        this.exerciseName = exerciseName;
    }

    public WorkoutSessionExercise() {}

    public void setWorkoutSets(List<WorkoutSet> workoutSets) {
        this.workoutSets = workoutSets;
    }

    public void setExerciseName(String exerciseName) {
        this.exerciseName = exerciseName;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public List<WorkoutSet> getWorkoutSets() {
        return workoutSets;
    }

    public void addWorkoutSet(WorkoutSet workoutSet) {
        workoutSets.add(workoutSet);
    }

    public void removeWorkoutSet(WorkoutSet workoutSet) {
        if (!workoutSets.contains(workoutSet)) {
            throw new NoSuchElementException("No such workoutSet");
        }

        workoutSets.remove(workoutSet);
    }
}
