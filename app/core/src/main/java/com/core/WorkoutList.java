package com.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class WorkoutList implements Iterable<WorkoutSession> {
    
    private List<WorkoutSession> workoutList = new ArrayList<>();

    public WorkoutList(int userID) {
        workoutList = fetchWorkoutsFromDatabase(userID);
    }

    @Override
    public Iterator<WorkoutSession> iterator() {
        return new Iterator<WorkoutSession>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < workoutList.size();
            }

            @Override
            public WorkoutSession next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException("No more elements to iterate");
                }
                return workoutList.get(currentIndex++);
            }
        };
    }

    public void addWorkout(WorkoutSession session) {
        workoutList.add(session);
    }

    public void removeWorkout(WorkoutSession session) {
        workoutList.remove(session);
    }

    public List<WorkoutSession> getSessions() {
        return new ArrayList<>(workoutList);
    }

    public boolean contains(WorkoutSession session) {
        return workoutList.contains(session);
    }

    private List<WorkoutSession> fetchWorkoutsFromDatabase(int userId) {

        List<WorkoutSession> sessions = new ArrayList<>();
        
        return sessions;
    }
}
