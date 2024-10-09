package com.core.comparators;

import java.io.Serializable;
import java.util.Comparator;

import com.core.WorkoutSession;

public class WorkoutSessionComparator implements Comparator<WorkoutSession>, Serializable {

    @Override
    public int compare(WorkoutSession o1, WorkoutSession o2) {
        String name1 = o1.getName();
        String name2 = o2.getName();

        if (name1 == null && name2 == null) return 0;
        if (name1 == null) return -1;
        if (name2 == null) return 1;


        return name1.compareTo(name2);
    }
    
}
