package com.rest;

import java.io.IOException;
import java.util.List;
import com.gruppe25.WorkoutSession; 

public interface FileSavingAPI {

    // Save all workout sessions to a file
    void saveWorkoutSessions(List<WorkoutSession> sessions) throws IOException;

    // Load all workout sessions from a file
    List<WorkoutSession> loadWorkoutSessions() throws IOException;
}
