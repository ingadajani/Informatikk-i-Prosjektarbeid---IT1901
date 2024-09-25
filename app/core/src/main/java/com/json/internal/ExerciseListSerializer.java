package com.json.internal;

import java.io.IOException;

import com.core.Exercise;
import com.core.ExerciseList;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

public class ExerciseListSerializer extends JsonSerializer<ExerciseList> {

    /*
     * Exercise Object Format:
     * 
     *  {
     *    "exercises": [....]
     * }
     */
  
    @Override
    public void serialize(ExerciseList exerciseList,
                          JsonGenerator jGen,
                          SerializerProvider serializerProvider) throws IOException {
      jGen.writeStartArray();
      for (Exercise exercise : exerciseList) {
        jGen.writeObject(exercise);
      }
      jGen.writeEndArray();
    }
  }