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

    public WorkoutSessionExercise(String exerciseName, Purpose purpose, Mechanics mechanics, Force force) {
        super(exerciseName, purpose, mechanics, force);
    }

    public WorkoutSessionExercise(Exercise exercise) {
        super(exercise.getExerciseName(), exercise.getPurpose(), exercise.getMechanics(), exercise.getForce());
    }

    public WorkoutSessionExercise() {}

    public void setWorkoutSets(List<WorkoutSet> workoutSets) {
        this.workoutSets = workoutSets;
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
