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
    
    {
    "userID": 10492
    "username": "username"
    "password": "Voff123!"
    "eMail": "username@gmail.com"
    "fullName": "firstname lastname"
    "workoutList": [{
         "name": "workoutName"
         "type": Type.STRENGTH
         "intensity": Intensity.HIGH
         "exercises": [{
             "name": "Benchpress"
             "workoutSets": [.....]
              }]
         }]
    "exerciseDatabase": [.....]
    }
    
   */

  @Override
  public void serialize(User user,
      JsonGenerator jGen,
      SerializerProvider serializerProvider) throws IOException {
    jGen.writeStartObject();

    jGen.writeNumberField("userID", user.getUserId());
    jGen.writeStringField("username", user.getUsername());
    jGen.writeStringField("password", user.getPassword());
    jGen.writeStringField("eMail", user.getEmail());
    jGen.writeStringField("fullName", user.getFullName());

    jGen.writeArrayFieldStart("workoutList");
    for (WorkoutSession session : user.getSessions()) {
      jGen.writeObject(session);
    }
    jGen.writeEndArray();

    jGen.writeObjectField("exerciseDatabase", user.getExercises());

    jGen.writeEndObject();
  }
}