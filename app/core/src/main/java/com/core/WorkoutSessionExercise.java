package com.core;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import com.core.enums.Force;
import com.core.enums.Mechanics;
import com.core.enums.Purpose;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.json.internal.WorkoutSetSerializer;

public class WorkoutSessionExercise extends Exercise {

    @JsonSerialize(using = WorkoutSetSerializer.class)
    private List<WorkoutSet> workoutSets = new ArrayList<>();

    @JsonSerialize(using = WorkoutSetSerializer.class)
    private List<WorkoutSet> warmupSets = new ArrayList<>();

    public WorkoutSessionExercise(
        String exerciseName, 
        Purpose purpose, 
        Mechanics mechanics, 
        Force force
    ) {
        super(exerciseName, purpose, mechanics, force);
    }

    public WorkoutSessionExercise(Exercise exercise) {
        super(exercise.getExerciseName(), 
            exercise.getPurpose(), 
            exercise.getMechanics(), 
            exercise.getForce());
    }

    public WorkoutSessionExercise() {}

    public void setWorkoutSets(List<WorkoutSet> workoutSets) {
        for (WorkoutSet set : workoutSets) {
            set.setSetNumber(workoutSets.size() + 1);
        }
        this.workoutSets = workoutSets;
    }

    public List<WorkoutSet> getWorkoutSets() {
        return workoutSets;
    }

    public void addWorkoutSet(WorkoutSet workoutSet) {
        workoutSet.setSetNumber(workoutSets.size() + 1);
        workoutSets.add(workoutSet);
    }

    public void removeWorkoutSet(WorkoutSet workoutSet) {
        if (!workoutSets.contains(workoutSet)) {
            throw new NoSuchElementException("No such workoutSet");
        }

        workoutSets.remove(workoutSet);
    }

    public void setWarmupSets(List<WorkoutSet> warmupSets) {
        for (WorkoutSet set : warmupSets) {
            set.setSetNumber(warmupSets.size() + 1);
        }
        this.warmupSets = warmupSets;
    }

    public List<WorkoutSet> getWarmupSets() {
        return warmupSets;
    }

    public void addWarmupSet(WorkoutSet warmupSet) {
        warmupSet.setSetNumber(warmupSets.size() + 1);
        warmupSets.add(warmupSet);
    }

    public void removeWarmuptSet(WorkoutSet warmupSet) {
        if (!warmupSets.contains(warmupSet)) {
            throw new NoSuchElementException("No such warmupSet");
        }

        warmupSets.remove(warmupSet);
    }
}
