package com.json.internal;

import java.io.IOException;

import com.core.User;
import com.core.WorkoutSession;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

public class UserSerializer extends JsonSerializer<User> {

    /*
     * Exercise Object Format:
     * 
     *  {
     *    "userID": 10492
     *    "username": "username"
     *    "password": "Voff123!"
     *    "eMail": "username@gmail.com"
     *    "fullName": "firstname lastname"
     *    "workoutSessions": [{
     *      "name": "workoutName"
     *      "type": Type.STRENGTH
     *      "intensity": Intensity.HIGH
     *      "exercises": [{
     *          "name": "Benchpress"
     *          "workoutSets": [.....]
     *       }]
     *    }]
     *    "savedExercises": {"exercises": [.....]}
     * }
     */
  
    @Override
    public void serialize(User user,
                          JsonGenerator jGen,
                          SerializerProvider serializerProvider) throws IOException {
      jGen.writeStartObject();
      
      jGen.writeStringField("userID", String.valueOf(user.getUserId()));
      jGen.writeStringField("username", user.getUsername());
      jGen.writeStringField("password", user.getPassword());
      jGen.writeStringField("eMail", user.getEmail());
      jGen.writeStringField("fullName", user.getFullName());

      jGen.writeArrayFieldStart("workoutSessions");
      for (WorkoutSession session : user.getSessions()) {
        jGen.writeObject(session);
      }
      jGen.writeEndArray();

      jGen.writeObjectField("exercises", user.getExercises());

      jGen.writeEndObject();
    }
  }