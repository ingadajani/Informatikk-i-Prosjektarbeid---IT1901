package com.json.internal;

import java.io.IOException;

import com.core.WorkoutList;
import com.core.WorkoutSession;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

public class WorkoutListSerializer extends JsonSerializer<WorkoutList> {

    /*
     * WorkoutList Object Format:
     * 
     *  {
     *    "workouts": [....]
     * }
     */
  
    @Override
    public void serialize(WorkoutList workoutList,
                          JsonGenerator jGen,
                          SerializerProvider serializerProvider) throws IOException {
      jGen.writeStartObject();
      jGen.writeArrayFieldStart("workouts");
      for (WorkoutSession session : workoutList) {
        jGen.writeObject(session);
      }
      jGen.writeEndArray();
      jGen.writeEndObject();
    }
  }