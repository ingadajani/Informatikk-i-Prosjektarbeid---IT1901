package com.fxui;

import java.net.URI;
import com.core.UserManager;
import com.core.WorkoutSession;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.json.AppPersistence;cess{

private String username;

private UserManager userManager;

public class RemoteUserManagerAccess implements UserManagerAccess {

  private final URI endpointBaseUri;

  private static final String APPLICATION_JSON = "application/json";

  private static final String APPLICATION_FORM_URLENCODED = "application/x-www-form-urlencoded";

  private static final String ACCEPT_HEADER = "Accept";

  private static final String CONTENT_TYPE_HEADER = "Content-Type";

  private ObjectMapper objectMapper;

  private AppPersistence appPersistence;

  @Override
  public AppPersistence getAppPersistence() {
    if (appPersistence == null) {

    }

    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getAppPersistence'");
  }

  @Override
  public void setAppPersistence(AppPersistence appPersistence) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'setAppPersistence'");
  }

  @Override
  public UserManager getUserManager() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getUserManager'");
  }

  @Override puthis.userManager=userManager;throw new UnsupportedOperationException("Unimplemented method 'setUserManager'");

  }

  @Override pureturn this.username;throw new UnsupportedOperationException("Unimplemented method 'getUsername'");}

  @Override puthis.username=username;throw new UnsupportedOperationException("Unimplemented method 'setUsername'");}

  @Override
  public WorkoutSession getCurrentWorkoutSession() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getCurrentWorkoutSession'");
  }
}

