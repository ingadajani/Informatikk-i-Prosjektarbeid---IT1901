package com.json.internal;

import java.io.IOException;
import com.core.Exercise;
import com.core.ExerciseList;
import com.core.User;
import com.core.UserManager;
import com.core.WorkoutList;
import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;
import com.core.WorkoutSet;
import com.core.enums.Intensity;
import com.core.enums.Type;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

public class AppModule extends SimpleModule {
    private static final String NAME = "AppModule";
    private static final VersionUtil VERSION_UTIL = new VersionUtil() {
    };

    public AppModule() {
        super(NAME, VERSION_UTIL.version());

        addSerializer(UserManager.class, new UserManagerSerializer());

        addSerializer(User.class, new UserSerializer());

        addSerializer(Exercise.class, new ExerciseSerializer());

        addSerializer(ExerciseList.class, new ExerciseListSerializer());

        addSerializer(WorkoutSession.class, new WorkoutSessionSerializer());

        addSerializer(WorkoutList.class, new WorkoutListSerializer());

        addSerializer(WorkoutSet.class, new WorkoutSetSerializer());

        addSerializer(WorkoutSessionExercise.class, new WorkoutSessionExerciseSerializer());
    }
}
