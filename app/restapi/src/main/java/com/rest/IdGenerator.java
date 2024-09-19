package com.rest;

import java.util.List;

import com.core.WorkoutSet;

public class IdGenerator {

    // Generate sessionId dynamically based on userId and session count
    public int generateSessionId(int userId, int sessionCount) {
        return Integer.parseInt(userId + String.format("%02d", sessionCount + 1)); // 101, 102, etc.
    }

    // Generate exerciseId dynamically based on userId and exercise count
    public int generateExerciseId(int userId, int exerciseCount) {
        return Integer.parseInt(userId + String.format("%03d", exerciseCount + 1)); // 1001, 1002, etc.
    }

    // Generate setId dynamically based on the number of sets in the exercise
    public int generateSetId(List<WorkoutSet> existingSets) {
        return existingSets.size() + 1; // 1, 2, 3, etc.
    }
}