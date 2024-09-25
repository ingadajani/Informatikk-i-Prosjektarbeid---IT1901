package com.json.internal;

import java.io.IOException;
import com.core.WorkoutSession;
import com.core.WorkoutSessionExercise;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

public class WorkoutSessionSerializer extends JsonSerializer<WorkoutSession> {

    /*
     * Workout Session Format:
     *  
     *  "sessionID": "1-01"
     *  "name": "workoutName"
     *  "type": Type.STRENGTH
     *  "intensity": Intensity.HIGH
     *  "exercises": [
     *   {
     *       "name": "Benchpress"
     *       "workoutSets": [.....]
     *   }, {
     *       "name": "Incline Benchpress"
     *       "workoutSets": [.....]
     *   }
     * ]
     */
  
    @Override
    public void serialize(WorkoutSession workoutSession,
                          JsonGenerator jGen,
                          SerializerProvider serializerProvider) throws IOException {
      jGen.writeStartObject();

      jGen.writeStringField("sessionID", "1-01");
      jGen.writeStringField("name", workoutSession.getName());
      jGen.writeObjectField("type", workoutSession.getType());
      jGen.writeObjectField("intensity", workoutSession.getIntensity());

      jGen.writeArrayFieldStart("exerciseList");
      for (WorkoutSessionExercise exercise : workoutSession.getExerciseList()) {
        jGen.writeObject(exercise);
      }
      jGen.writeEndArray();

      jGen.writeEndObject();
    }
  }