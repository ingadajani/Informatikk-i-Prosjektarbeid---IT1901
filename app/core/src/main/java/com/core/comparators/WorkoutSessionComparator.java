package com.core.comparators;

import java.util.Comparator;

import com.core.WorkoutSession;

public class WorkoutSessionComparator implements Comparator<WorkoutSession> {

    @Override
    public int compare(WorkoutSession o1, WorkoutSession o2) {
        return o1.getName().compareTo(o2.getName());
    }
    
}
