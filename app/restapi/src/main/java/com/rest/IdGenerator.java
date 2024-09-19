package com.rest;

import java.util.List;

import com.core.WorkoutSet;

public class IdGenerator {

    public String generateSessionId(int userId, int sessionCount) {
        return String.format("%d-%03d", userId, sessionCount + 1);  // sessionCount starts from 1 (101, 102, etc.)
    }

    public String generateExerciseId(int userId, int exerciseCount) {
        return String.format("%d-%04d", userId, exerciseCount + 1);  // exerciseCount starts from 1 (1001, 1002, etc.)
    }

    public int generateSetId(List<String> existingSets) {
        return existingSets.size() + 1;  // setId starts from 1, 2, 3, etc.
    }
}